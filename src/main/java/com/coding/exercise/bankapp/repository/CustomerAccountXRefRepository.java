package com.coding.exercise.bankapp.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.coding.exercise.bankapp.model.CustomerAccountXRef;

@Repository
public interface CustomerAccountXRefRepository extends CrudRepository<CustomerAccountXRef, UUID> {
    List<CustomerAccountXRef> findByCustomerNumber(Long customerNumber);
    Optional<CustomerAccountXRef> findByCustomerNumberAndAccountNumber(Long customerNumber, Long accountNumber);
    void deleteByCustomerNumber(Long customerNumber);
    void deleteByAccountNumber(Long accountNumber);
}
