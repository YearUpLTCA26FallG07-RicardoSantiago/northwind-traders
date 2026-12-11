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
        basicDataSource.setPassword("yearup");

        Connection connection = basicDataSource.getConnection();
        System.out.println("Successfully connected to Northwind!");


        String sqlAllProducts = """
                SELECT
                *
                FROM
                products
                """;

        PreparedStatement statemnet = connection.prepareStatement(sqlAllProducts);


    }



}
