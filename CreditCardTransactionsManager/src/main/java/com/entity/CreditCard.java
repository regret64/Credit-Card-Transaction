package com.entity;

import java.time.LocalDate;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;

import jakarta.persistence.Column;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;

import jakarta.persistence.OneToMany;

import jakarta.persistence.Table;

@Entity

@Table(name = "credit_card")

public class CreditCard {

    @Id

    @Column(name = "credit_card_id")

    private String creditCardId;

    @Column(name = "card_number")

    private String cardNumber;

    @Column(name = "card_holder_name")

    private String cardHolderName;

    @Column(name = "card_type")

    private String cardType;

    @Column(name = "payment_network")

    private String paymentNetwork;

    @Column(name = "issued_date")

    private LocalDate issuedDate;

    @Column(name = "credit_limit")

    private double creditLimit;

    @Column(name = "available_credit")

    private double availableCredit;

    @Column(name = "reward_points")

    private int rewardPoints;

    @Column(name = "card_status")

    private String cardStatus;

    @Column(name = "expiry_month")

    private int expiryMonth;

    @Column(name = "expiry_year")

    private int expiryYear;

    @Column(name = "cvv")

    private int cvv;

    @JsonIgnore

    @OneToMany(mappedBy = "creditCard", cascade = CascadeType.ALL)

    private List<Transaction> transactions;

    public CreditCard() {

    }

    public CreditCard(String creditCardId, String cardNumber, String cardHolderName, String cardType,

            String paymentNetwork, LocalDate issuedDate, double creditLimit, double availableCredit, int rewardPoints,

            String cardStatus, int expiryMonth, int expiryYear, int cvv) {

        this.creditCardId = creditCardId;

        this.cardNumber = cardNumber;

        this.cardHolderName = cardHolderName;

        this.cardType = cardType;

        this.paymentNetwork = paymentNetwork;

        this.issuedDate = issuedDate;

        this.creditLimit = creditLimit;

        this.availableCredit = availableCredit;

        this.rewardPoints = rewardPoints;

        this.cardStatus = cardStatus;

        this.expiryMonth = expiryMonth;

        this.expiryYear = expiryYear;

        this.cvv = cvv;

    }

    public CreditCard(String creditCardId, String cardNumber, String cardHolderName, String cardType,

            String paymentNetwork, LocalDate issuedDate, double creditLimit, double availableCredit, int rewardPoints,

            String cardStatus, int expiryMonth, int expiryYear, int cvv, List<Transaction> transactions) {

        this.creditCardId = creditCardId;

        this.cardNumber = cardNumber;

        this.cardHolderName = cardHolderName;

        this.cardType = cardType;

        this.paymentNetwork = paymentNetwork;

        this.issuedDate = issuedDate;

        this.creditLimit = creditLimit;

        this.availableCredit = availableCredit;

        this.rewardPoints = rewardPoints;

        this.cardStatus = cardStatus;

        this.expiryMonth = expiryMonth;

        this.expiryYear = expiryYear;

        this.cvv = cvv;

        this.transactions = transactions;

    }

    public String getCreditCardId() {

        return creditCardId;

    }

    public void setCreditCardId(String creditCardId) {

        this.creditCardId = creditCardId;

    }

    public String getCardNumber() {

        return cardNumber;

    }

    public void setCardNumber(String cardNumber) {

        this.cardNumber = cardNumber;

    }

    public String getCardHolderName() {

        return cardHolderName;

    }

    public void setCardHolderName(String cardHolderName) {

        this.cardHolderName = cardHolderName;

    }

    public String getCardType() {

        return cardType;

    }

    public void setCardType(String cardType) {

        this.cardType = cardType;

    }

    public String getPaymentNetwork() {

        return paymentNetwork;

    }

    public void setPaymentNetwork(String paymentNetwork) {

        this.paymentNetwork = paymentNetwork;

    }

    public LocalDate getIssuedDate() {

        return issuedDate;

    }

    public void setIssuedDate(LocalDate issuedDate) {

        this.issuedDate = issuedDate;

    }

    public double getCreditLimit() {

        return creditLimit;

    }

    public void setCreditLimit(double creditLimit) {

        this.creditLimit = creditLimit;

    }

    public double getAvailableCredit() {

        return availableCredit;

    }

    public void setAvailableCredit(double availableCredit) {

        this.availableCredit = availableCredit;

    }

    public int getRewardPoints() {

        return rewardPoints;

    }

    public void setRewardPoints(int rewardPoints) {

        this.rewardPoints = rewardPoints;

    }

    public String getCardStatus() {

        return cardStatus;

    }

    public void setCardStatus(String cardStatus) {

        this.cardStatus = cardStatus;

    }

    public int getExpiryMonth() {

        return expiryMonth;

    }

    public void setExpiryMonth(int expiryMonth) {

        this.expiryMonth = expiryMonth;

    }

    public int getExpiryYear() {

        return expiryYear;

    }

    public void setExpiryYear(int expiryYear) {

        this.expiryYear = expiryYear;

    }

    public int getCvv() {

        return cvv;

    }

    public void setCvv(int cvv) {

        this.cvv = cvv;

    }

    public List<Transaction> getTransactions() {

        return transactions;

    }

    public void setTransactions(List<Transaction> transactions) {

        this.transactions = transactions;

    }

}
