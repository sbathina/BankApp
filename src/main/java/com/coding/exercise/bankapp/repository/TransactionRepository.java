package com.coding.exercise.bankapp.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.coding.exercise.bankapp.model.Transaction;

@Repository
public interface TransactionRepository extends CrudRepository<Transaction, UUID> {

    public Optional<List<Transaction>> findByAccountNumber(Long accountNumber);
    void deleteByAccountNumber(Long accountNumber);
    
}
