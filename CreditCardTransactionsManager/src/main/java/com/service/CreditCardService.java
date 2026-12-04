package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.entity.CreditCard;

import com.exception.InvalidCreditCardException;

import com.repository.CreditCardRepository;

@Service

public class CreditCardService implements ICreditCardService {

    @Autowired

    private CreditCardRepository repository;

    @Override

    public CreditCard addCreditCard(CreditCard creditCard) {

        return repository.save(creditCard);

    }

    @Override

    public CreditCard getCreditCardById(String creditCardId) {

        return repository.findById(creditCardId)

                .orElseThrow(

                        () -> new InvalidCreditCardException("Credit Card Id " + creditCardId + " does not exist"));

    }

    @Override

    public CreditCard updateStatus(String creditCardId, String status) {

        CreditCard card = repository.findById(creditCardId)

                .orElseThrow(

                        () -> new InvalidCreditCardException("Credit Card Id " + creditCardId + " does not exist"));

        card.setCardStatus(status);

        return repository.save(card);

    }

    @Override

    public CreditCard getCreditCardByNumber(String cardNumber) {

        return repository.findByCardNumber(cardNumber)

                .orElseThrow(() -> new InvalidCreditCardException("Credit card not found with number: " + cardNumber));

    }

    @Override

    public List<CreditCard> getActiveCreditCardsByNetwork(String paymentNetwork) {

        if (paymentNetwork == null) {

            return List.of();

        }

        return repository.findByPaymentNetworkIgnoreCaseAndCardStatusIgnoreCase(paymentNetwork, paymentNetwork);

    }

    @Override

    public List<CreditCard> getCreditCardsByLimit(double creditLimit) {

        return repository.findByCreditLimitGreaterThanEqual(creditLimit);

    }

    @Override

    public CreditCard getCreditCardByTransactionId(String transactionId) {

        return repository.findCreditCardByTransactionId(transactionId)

                .orElseThrow(

                        () -> new InvalidCreditCardException("Transaction id " + transactionId + " does not exist"));

    }

    @Override

    public List<CreditCard> getCreditCardsWithPendingTransaction() {

        return repository.findDistinctCreditCardsWithPendingTransactions();

    }

}