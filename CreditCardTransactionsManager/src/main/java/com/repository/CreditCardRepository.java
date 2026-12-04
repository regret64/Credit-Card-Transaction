package com.repository;

import java.util.List;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.entity.CreditCard;

@Repository

public interface CreditCardRepository extends JpaRepository<CreditCard, String> {

    Optional<CreditCard> findByCardNumber(String cardNumber);

    List<CreditCard> findByPaymentNetworkIgnoreCaseAndCardStatusIgnoreCase(String paymentNetwork, String cardStatus);

    List<CreditCard> findByCreditLimitGreaterThanEqual(double creditLimit);

}
