package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.entity.Transaction;

import com.exception.InvalidCreditCardException;

import com.service.ITransactionService;

@RestController

@RequestMapping("/transactions")

public class TransactionController {

    @Autowired

    private ITransactionService service;

    @PostMapping("/{creditCardId}")

    public ResponseEntity<Transaction> addTransaction(@PathVariable("creditCardId") String creditCardId,

            @RequestBody Transaction transactionObj) throws InvalidCreditCardException {

        Transaction added = service.addTransaction(creditCardId, transactionObj);

        return new ResponseEntity<>(added, HttpStatus.OK);

    }

    @GetMapping("/{transactionId}")

    public ResponseEntity<Transaction> getTransactionById(@PathVariable("transactionId") String transactionId)

            throws InvalidCreditCardException {

        Transaction transaction = service.getTransactionById(transactionId);

        return new ResponseEntity<>(transaction, HttpStatus.OK);

    }

    @GetMapping("/merchant/{merchantType}/{transactionStatus}")

    public ResponseEntity<List<Transaction>> getTransactionsByMerchantTypeAndStatus(

            @PathVariable("merchantType") String merchantType,

            @PathVariable("transactionStatus") String transactionStatus) {

        List<Transaction> transactions = service.getTransactionsByMerchantTypeAndStatus(merchantType,
                transactionStatus);

        return new ResponseEntity<>(transactions, HttpStatus.OK);

    }

    @PutMapping("/cancel/{transactionId}")

    public ResponseEntity<Transaction> cancelTransaction(@PathVariable("transactionId") String transactionId)

            throws InvalidCreditCardException {

        Transaction cancelled = service.cancelTransaction(transactionId);

        return new ResponseEntity<>(cancelled, HttpStatus.OK);

    }
}