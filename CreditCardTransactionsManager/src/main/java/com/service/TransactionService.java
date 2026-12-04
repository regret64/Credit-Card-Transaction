package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.entity.CreditCard;

import com.entity.Transaction;

import com.exception.InvalidCreditCardException;

import com.repository.CreditCardRepository;

import com.repository.TransactionRepository;

@Service

public class TransactionService implements ITransactionService {

    @Autowired

    private TransactionRepository transactionRepository;

    @Autowired
    private CreditCardRepository creditCardRepository;

    @Override

    public Transaction addTransaction(String creditCardId, Transaction transactionObj)

            throws InvalidCreditCardException {

        CreditCard card = creditCardRepository.findById(creditCardId)

                .orElseThrow(() -> new InvalidCreditCardException(

                        "Credit card id " + creditCardId + " does not exist"));

        transactionObj.setCreditCard(card);

        return transactionRepository.save(transactionObj);

    }

    @Override

    public Transaction getTransactionById(String transactionId) throws InvalidCreditCardException {

        return transactionRepository.findById(transactionId)

                .orElseThrow(() -> new InvalidCreditCardException(

                        "Transaction id " + transactionId + " does not exist"));

    }

    @Override

    public List<Transaction> getTransactionsByMerchantTypeAndStatus(String merchantType, String transactionStatus) {

        return transactionRepository.findByMerchantTypeIgnoreCaseAndTransactionStatusIgnoreCase(merchantType,
                transactionStatus);

    }

    @Override

    public Transaction cancelTransaction(String transactionId) throws InvalidCreditCardException {

        Transaction transaction = getTransactionById(transactionId);

        transaction.setTransactionStatus("cancelled");

        return transactionRepository.save(transaction);

    }

}