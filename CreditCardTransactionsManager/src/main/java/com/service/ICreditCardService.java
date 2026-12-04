package com.service;

import java.util.List;
import com.entity.CreditCard;

public interface ICreditCardService {
    CreditCard addCreditCard(CreditCard creditCard);

    CreditCard getCreditCardById(String creditCardId);

    CreditCard updateStatus(String creditCardId, String status);

    CreditCard getCreditCardByNumber(String cardNumber);

    List<CreditCard> getActiveCreditCardsByNetwork(String paymentNetwork);

    List<CreditCard> getCreditCardsByLimit(double creditLimit);
}
