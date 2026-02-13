package com.ussd.admin.repo.secondary;

import com.ussd.admin.model.UssdCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SecondaryRepository extends JpaRepository<UssdCode, Long> {
}
