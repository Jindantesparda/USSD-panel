package com.ussd.admin.repo.primary;

import com.ussd.admin.model.UssdCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrimaryRepository extends JpaRepository<UssdCode, Long> {
}
