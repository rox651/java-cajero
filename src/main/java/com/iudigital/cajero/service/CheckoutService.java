package com.iudigital.cajero.service;

import com.iudigital.cajero.model.Purchase;

import java.util.List;

public interface CheckoutService {

    void processPurchases(List<Purchase> purchases);
}


