package com.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;

import jakarta.persistence.JoinColumn;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity

@Table(name = "transaction")

public class Transaction {

    @Id

    @Column(name = "transaction_id")

    private String transactionId;

    @Column(name = "transaction_date")

    private LocalDate transactionDate;

    @Column(name = "transaction_type")

    private String transactionType;

    @Column(name = "transaction_amount")

    private double transactionAmount;

    @Column(name = "merchant_name")

    private String merchantName;

    @Column(name = "merchant_type")

    private String merchantType;

    @Column(name = "transaction_status")

    private String transactionStatus;

    @ManyToOne

    @JoinColumn(name = "credit_card_id")

    private CreditCard creditCard;

    public Transaction() {

    }

    public Transaction(String transactionId, LocalDate transactionDate, String transactionType,

            double transactionAmount, String merchantName, String merchantType, String transactionStatus,

            CreditCard creditCard) {

        this.transactionId = transactionId;

        this.transactionDate = transactionDate;

        this.transactionType = transactionType;

        this.transactionAmount = transactionAmount;

        this.merchantName = merchantName;

        this.merchantType = merchantType;

        this.transactionStatus = transactionStatus;

        this.creditCard = creditCard;

    }

    public String getTransactionId() {

        return transactionId;

    }

    public void setTransactionId(String transactionId) {

        this.transactionId = transactionId;

    }

    public LocalDate getTransactionDate() {

        return transactionDate;

    }

    public void setTransactionDate(LocalDate transactionDate) {

        this.transactionDate = transactionDate;

    }

    public String getTransactionType() {

        return transactionType;

    }

    public void setTransactionType(String transactionType) {

        this.transactionType = transactionType;

    }

    public double getTransactionAmount() {

        return transactionAmount;

    }

    public void setTransactionAmount(double transactionAmount) {

        this.transactionAmount = transactionAmount;

    }

    public String getMerchantName() {

        return merchantName;

    }

    public void setMerchantName(String merchantName) {

        this.merchantName = merchantName;

    }

    public String getMerchantType() {

        return merchantType;

    }

    public void setMerchantType(String merchantType) {

        this.merchantType = merchantType;

    }

    public String getTransactionStatus() {

        return transactionStatus;

    }

    public void setTransactionStatus(String transactionStatus) {

        this.transactionStatus = transactionStatus;

    }

    public CreditCard getCreditCard() {

        return creditCard;

    }

    public void setCreditCard(CreditCard creditCard) {

        this.creditCard = creditCard;

    }

}
