package com.ussd.admin.service;

import com.ussd.admin.model.UssdCode;
import com.ussd.admin.repo.primary.PrimaryRepository;
import com.ussd.admin.repo.secondary.SecondaryRepository;
import com.ussd.admin.repo.tertiary.TertiaryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UssdCodeSyncService {

    private static final Logger log = LoggerFactory.getLogger(UssdCodeSyncService.class);

    private final PrimaryRepository primaryRepo;
    private final SecondaryRepository secondaryRepo;
    private final TertiaryRepository tertiaryRepo;

    public UssdCodeSyncService(PrimaryRepository primaryRepo, SecondaryRepository secondaryRepo,
            TertiaryRepository tertiaryRepo) {
        this.primaryRepo = primaryRepo;
        this.secondaryRepo = secondaryRepo;
        this.tertiaryRepo = tertiaryRepo;
    }

    /**
     * Saves code to all 3 databases.
     * Logs errors if any DB fails but attempts to save to others.
     */
    public UssdCode saveToAll(UssdCode code) {
        log.info("Starting sync save for code: {}", code.getCode());

        UssdCode savedPrimary = null;
        try {
            savedPrimary = primaryRepo.save(code);
            log.info("Saved to Primary DB");
        } catch (Exception e) {
            log.error("Failed to save to Primary DB", e);
        }

        try {
            // We create a new instance or copy properties if needed,
            // but sharing the same entity instance across contexts might cause detachment
            // issues
            // if we reuse the exact satisfied 'savedPrimary' with an ID.

            UssdCode codeCopy = new UssdCode();
            codeCopy.setCode(code.getCode());
            codeCopy.setDescription(code.getDescription());
            codeCopy.setActive(code.isActive());

            secondaryRepo.save(codeCopy);
            log.info("Saved to Secondary DB");
        } catch (Exception e) {
            log.error("Failed to save to Secondary DB", e);
        }

        try {
            UssdCode codeCopy2 = new UssdCode();
            codeCopy2.setCode(code.getCode());
            codeCopy2.setDescription(code.getDescription());
            codeCopy2.setActive(code.isActive());

            tertiaryRepo.save(codeCopy2);
            log.info("Saved to Tertiary DB");
        } catch (Exception e) {
            log.error("Failed to save to Tertiary DB", e);
        }

        return savedPrimary != null ? savedPrimary : code;
    }

    public List<UssdCode> getAll() {
        try {
            return primaryRepo.findAll();
        } catch (Exception e) {
            log.warn("Primary DB down, trying Secondary...", e);
            try {
                return secondaryRepo.findAll();
            } catch (Exception ex) {
                log.warn("Secondary DB down, trying Tertiary...", ex);
                return tertiaryRepo.findAll();
            }
        }
    }
}
