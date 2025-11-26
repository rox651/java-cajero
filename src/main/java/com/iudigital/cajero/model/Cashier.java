package com.iudigital.cajero.model;

public class Cashier implements Runnable {

    private final String name;
    private final Purchase purchase;

    public Cashier(String name, Purchase purchase) {
        this.name = name;
        this.purchase = purchase;
    }

    @Override
    public void run() {
        long start = System.currentTimeMillis();
        System.out.println("Cajera " + name + " empieza a cobrar al cliente " + purchase.getCustomerName());

        for (PurchaseItem item : purchase.getItems()) {
            Product product = item.getProduct();
            int quantity = item.getQuantity();

            int timeMs = item.getTotalProcessingTimeMs();
            try {
                Thread.sleep(timeMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            double totalPrice = item.getTotalPrice();

            System.out.println("Cajera " + name
                    + " procesa producto: " + product.getName()
                    + " | Cantidad: " + quantity
                    + " | Precio unitario: " + product.getPrice()
                    + " | Costo total producto: " + totalPrice
                    + " | Tiempo en procesar (ms): " + timeMs);
        }

        long end = System.currentTimeMillis();
        long totalTime = end - start;
        System.out.println("Cajera " + name + " termina con cliente "
                + purchase.getCustomerName()
                + ". Total compra: " + purchase.getTotalPrice()
                + " | Tiempo total de cobro (ms): " + totalTime);
        System.out.println("-----------------------------------------------------");
    }
}


