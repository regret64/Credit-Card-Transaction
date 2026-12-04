package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.entity.Transaction;

@Repository

public interface TransactionRepository extends JpaRepository<Transaction, String> {

    List<Transaction> findByMerchantTypeIgnoreCaseAndTransactionStatusIgnoreCase(String merchantType,

            String transactionStatus);

}
