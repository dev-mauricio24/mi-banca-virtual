package com.mibancavirtual.persistence.repository;

import com.mibancavirtual.persistence.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existsByDocument(String document);
}
