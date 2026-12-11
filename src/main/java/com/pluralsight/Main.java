package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) throws SQLException {

        BasicDataSource basicDataSource = new BasicDataSource();

        basicDataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        basicDataSource.setUsername("root");
        basicDataSource.setPassword("yearup26");

        Connection connection = basicDataSource.getConnection();
        System.out.println("Successfully connected to Northwind!");


        String sqlAllProducts = """
                SELECT
                productID,
                ProductName,
                UnitPrice,
                UnitsInStock
                FROM
                products
                """;

        PreparedStatement statement = connection.prepareStatement(sqlAllProducts);

        ResultSet resultSet = statement.executeQuery();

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
        resultSet.close();
        statement.close();
        connection.close();
        basicDataSource.close();
    }
}
