package com.service;

import java.util.List;
import com.entity.Transaction;
import com.exception.InvalidCreditCardException;

public interface ITransactionService {
    Transaction addTransaction(String creditCardId, Transaction transactionObj) throws InvalidCreditCardException;
    Transaction getTransactionById(String transactionId) throws InvalidCreditCardException;
    List<Transaction> getTransactionsByMerchantTypeAndStatus(String merchantType, String transactionStatus);
    Transaction cancelTransaction(String transactionId) throws InvalidCreditCardException;
}
