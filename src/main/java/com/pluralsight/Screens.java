package com.pluralsight;

import com.pluralsight.DAO.ProductDAO;
import utils.Console;

import java.sql.SQLException;

public class Screens {

    public static void homeScreen() throws SQLException {

        int choice;

        do {

            System.out.print("""
                    
                    ==============================
                    Welcome to Northwind Traders
                    ==============================
                    
                    What do you want to do?
                    
                    1) Display all products
                    2) Display all customers
                    0) Exit
                    
                    """);

            choice = Console.promptForInt("Select an option: ");


            switch (choice) {
                case 1 -> ProductDAO.displayAllProducts();

                case 2 -> System.out.println();//Display  all customers();

                case 0 -> System.out.println("Have a nice day!");

                default -> System.out.println("Please select an option listed above");
            }
        } while (choice != 0);
    }
}
