package com.iudigital.cajero.model;

import java.util.ArrayList;
import java.util.List;

public class Purchase {

    private String customerName;
    private final List<PurchaseItem> items = new ArrayList<>();

    public Purchase(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<PurchaseItem> getItems() {
        return items;
    }

    public void addItem(PurchaseItem item) {
        items.add(item);
    }

    public double getTotalPrice() {
        return items.stream()
                .mapToDouble(PurchaseItem::getTotalPrice)
                .sum();
    }
}


