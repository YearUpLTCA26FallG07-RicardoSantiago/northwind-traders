package com.pluralsight.DAO;

import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;

public class ProductDAO {

    private BasicDataSource basicDataSource;

    public ProductDAO(BasicDataSource basicDataSource) {
        this.basicDataSource = basicDataSource;
    }

    public static void displayAllProducts() throws SQLException {

        String sqlAllProducts = """
                SELECT
                productID,
                ProductName,
                UnitPrice,
                UnitsInStock
                FROM
                products
                """;

        try (Connection connection = basicDataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sqlAllProducts);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                int productID = resultSet.getInt("productID");
                String productName = resultSet.getString("productName");
                BigDecimal unitPrice = resultSet.getBigDecimal("unitPrice");
                int unitsInStock = resultSet.getInt("unitsInStock");

                System.out.printf("%-12s%d%n", "Product ID:", productID);
                System.out.printf("%-12s%s%n", "Name:", productName);
                System.out.printf("%-12s%.2f%n", "Price:", unitPrice);
                System.out.printf("%-12s%d%n", "In Stock:", unitsInStock);
                System.out.println("======================");

            }
        }
    }
}

