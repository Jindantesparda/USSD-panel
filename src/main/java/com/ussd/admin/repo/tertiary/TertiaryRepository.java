package com.ussd.admin.repo.tertiary;

import com.ussd.admin.model.UssdCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TertiaryRepository extends JpaRepository<UssdCode, Long> {
}
