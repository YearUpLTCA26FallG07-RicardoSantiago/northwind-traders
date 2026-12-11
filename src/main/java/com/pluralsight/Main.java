package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;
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
                *
                FROM
                products
                """;

        PreparedStatement statement = connection.prepareStatement(sqlAllProducts);

        ResultSet resultSet = statement.executeQuery();

        while (resultSet.next()) {

            String productName = resultSet.getString("productName");

            System.out.println(productName);

        }
        resultSet.close();
        statement.close();
        connection.close();
        basicDataSource.close();
    }
}
