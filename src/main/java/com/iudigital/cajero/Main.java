package com.iudigital.cajero;

import com.iudigital.cajero.model.Product;
import com.iudigital.cajero.model.Purchase;
import com.iudigital.cajero.model.PurchaseItem;
import com.iudigital.cajero.repository.ProductRepository;
import com.iudigital.cajero.repository.impl.JdbcProductRepository;
import com.iudigital.cajero.service.CheckoutService;
import com.iudigital.cajero.service.ProductService;
import com.iudigital.cajero.service.impl.CheckoutServiceImpl;
import com.iudigital.cajero.service.impl.ProductServiceImpl;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        ProductRepository productRepository = new JdbcProductRepository();
        ProductService productService = new ProductServiceImpl(productRepository);

        List<Product> products = productService.getAllProducts();

        if (products.isEmpty()) {
            System.out.println("No hay productos en la base de datos. Asegúrate de ejecutar el script SQL primero.");
            return;
        }

        System.out.println("Productos disponibles en el sistema:");
        for (Product product : products) {
            System.out.println(product.getId() + " - " + product.getName()
                    + " | Precio: " + product.getPrice()
                    + " | Tiempo por unidad (ms): " + product.getProcessingTimeMs());
        }
        System.out.println("=====================================================");

        List<Purchase> purchases = createSamplePurchases(products);

        CheckoutService checkoutService = new CheckoutServiceImpl();
        checkoutService.processPurchases(purchases);

        closeMySQLDriver();

        System.exit(0);
    }

    private static void closeMySQLDriver() {
        try {
            java.util.Enumeration<java.sql.Driver> drivers = DriverManager.getDrivers();
            while (drivers.hasMoreElements()) {
                java.sql.Driver driver = drivers.nextElement();
                if (driver.getClass().getName().contains("mysql")) {
                    DriverManager.deregisterDriver(driver);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar el driver de MySQL: " + e.getMessage());
        }
    }

    private static List<Purchase> createSamplePurchases(List<Product> products) {
        List<Purchase> purchases = new ArrayList<>();

        if (products.size() < 3) {
            System.out.println("Se necesitan al menos 3 productos en la tabla 'products' para la demo.");
            return purchases;
        }

        Product p1 = products.get(0);
        Product p2 = products.get(1);
        Product p3 = products.get(2);

        Purchase purchase1 = new Purchase("Cliente 1");
        purchase1.addItem(new PurchaseItem(p1, 2));
        purchase1.addItem(new PurchaseItem(p2, 1));

        Purchase purchase2 = new Purchase("Cliente 2");
        purchase2.addItem(new PurchaseItem(p2, 3));
        purchase2.addItem(new PurchaseItem(p3, 1));

        Purchase purchase3 = new Purchase("Cliente 3");
        purchase3.addItem(new PurchaseItem(p1, 1));
        purchase3.addItem(new PurchaseItem(p3, 4));

        purchases.add(purchase1);
        purchases.add(purchase2);
        purchases.add(purchase3);

        return purchases;
    }
}
