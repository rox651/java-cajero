package com.iudigital.cajero.service.impl;

import com.iudigital.cajero.model.Cashier;
import com.iudigital.cajero.model.Purchase;
import com.iudigital.cajero.service.CheckoutService;

import java.util.ArrayList;
import java.util.List;

public class CheckoutServiceImpl implements CheckoutService {

    @Override
    public void processPurchases(List<Purchase> purchases) {
        List<Thread> threads = new ArrayList<>();

        long start = System.currentTimeMillis();

        int cashierNumber = 1;
        for (Purchase purchase : purchases) {
            Cashier cashier = new Cashier("Cajera-" + cashierNumber, purchase);
            Thread thread = new Thread(cashier);
            threads.add(thread);
            thread.start();
            cashierNumber++;
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        long end = System.currentTimeMillis();
        long totalTime = end - start;
        System.out.println("Tiempo total de cobro para todas las compras (ms): " + totalTime);
    }
}


