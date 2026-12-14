package com.productapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.productapp.model.Product;
import com.productapp.util.DBConnection;

public class ProductDAO {
    public boolean addProduct(Product product) {
        String sql = "INSERT INTO product(product_name, price) VALUES(?, ?)";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, product.getProductName());
            statement.setBigDecimal(2, product.getPrice());
            return statement.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new IllegalStateException("Unable to add product", ex);
        }
    }

    public List<Product> getAllProducts() {
        String sql = "SELECT product_id, product_name, price FROM product ORDER BY product_id";
        List<Product> products = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                products.add(readProduct(results));
            }
            return products;
        } catch (SQLException ex) {
            throw new IllegalStateException("Unable to list products", ex);
        }
    }

    public Product getProductById(int id) {
        String sql = "SELECT product_id, product_name, price FROM product WHERE product_id = ?";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet results = statement.executeQuery()) {
                return results.next() ? readProduct(results) : null;
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Unable to find product", ex);
        }
    }

    public boolean updateProduct(Product product) {
        String sql = "UPDATE product SET product_name = ?, price = ? WHERE product_id = ?";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, product.getProductName());
            statement.setBigDecimal(2, product.getPrice());
            statement.setInt(3, product.getProductId());
            return statement.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new IllegalStateException("Unable to update product", ex);
        }
    }

    public boolean deleteProduct(int id) {
        String sql = "DELETE FROM product WHERE product_id = ?";
        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new IllegalStateException("Unable to delete product", ex);
        }
    }

    private Product readProduct(ResultSet result) throws SQLException {
        return new Product(result.getInt("product_id"), result.getString("product_name"), result.getBigDecimal("price"));
    }
}
