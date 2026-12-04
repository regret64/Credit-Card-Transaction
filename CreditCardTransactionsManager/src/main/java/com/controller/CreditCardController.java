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

import com.entity.CreditCard;

import com.service.ICreditCardService;

@RestController

@RequestMapping("/creditcards")

public class CreditCardController {

    @Autowired

    private ICreditCardService service;

    @PostMapping

    public ResponseEntity<CreditCard> addCreditCard(@RequestBody CreditCard creditCard) {

        CreditCard added = service.addCreditCard(creditCard);

        return new ResponseEntity<>(added, HttpStatus.OK);

    }

    @GetMapping("/{creditCardId}")

    public ResponseEntity<CreditCard> viewCreditCardById(@PathVariable("creditCardId") String creditCardId) {

        CreditCard card = service.getCreditCardById(creditCardId);

        return new ResponseEntity<>(card, HttpStatus.OK);

    }

    @PutMapping("/{creditCardId}/{cardStatus}")

    public ResponseEntity<CreditCard> updateStatus(@PathVariable("creditCardId") String creditCardId,

            @PathVariable("cardStatus") String cardStatus) {

        CreditCard updated = service.updateStatus(creditCardId, cardStatus);
        return new ResponseEntity<>(updated, HttpStatus.OK);

    }

    @GetMapping("/number/{cardNumber}")

    public ResponseEntity<CreditCard> viewCreditCardByNumber(@PathVariable("cardNumber") String cardNumber) {

        CreditCard card = service.getCreditCardByNumber(cardNumber);

        return new ResponseEntity<>(card, HttpStatus.OK);

    }

    @GetMapping("/network/{paymentNetwork}")

    public ResponseEntity<List<CreditCard>> viewActiveCreditCardsByNetwork(

            @PathVariable("paymentNetwork") String paymentNetwork) {

        List<CreditCard> cards = service.getActiveCreditCardsByNetwork(paymentNetwork);

        return new ResponseEntity<>(cards, HttpStatus.OK);

    }

    @GetMapping("/limit/{creditLimit}")

    public ResponseEntity<List<CreditCard>> viewCreditCardsByLimit(@PathVariable("creditLimit") double creditLimit) {

        List<CreditCard> cards = service.getCreditCardsByLimit(creditLimit);

        return new ResponseEntity<>(cards, HttpStatus.OK);

    }

}