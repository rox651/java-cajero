package com.iudigital.cajero.repository.impl;

import com.iudigital.cajero.model.Product;
import com.iudigital.cajero.repository.ProductRepository;
import com.iudigital.cajero.util.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcProductRepository implements ProductRepository {

    @Override
    public List<Product> findAll() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT id, name, price, processing_time_ms FROM products";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setProcessingTimeMs(rs.getInt("processing_time_ms"));

                products.add(product);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar productos: " + e.getMessage());
        }

        return products;
    }

    @Override
    public Product findById(int id) {
        String sql = "SELECT id, name, price, processing_time_ms FROM products WHERE id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Product product = new Product();
                    product.setId(rs.getInt("id"));
                    product.setName(rs.getString("name"));
                    product.setPrice(rs.getDouble("price"));
                    product.setProcessingTimeMs(rs.getInt("processing_time_ms"));
                    return product;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar producto por id: " + e.getMessage());
        }

        return null;
    }
}


