package com.pluralsight.userinterface;

import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;
import java.util.Scanner;

public class Screen {

    public void display(BasicDataSource dataSource, Scanner scanner){
        while(true) {
            try {
                DataManager dataManager = new DataManager(dataSource);
                System.out.println("Welcome to Northwind Shippers, please select the following:");
                System.out.println("""
                        1) Add Shipper
                        2) Update Shipper Phone
                        3) Remove a shipper
                        4) Exit
                        """);
                int choice = scanner.nextInt();
                scanner.nextLine();
                if(choice == 4) return;
                switch(choice){
                    case 1 -> dataManager.insertShipper(scanner);
                    case 2 -> dataManager.updatePhoneNumber(scanner);
                    case 3 -> dataManager.deleteShipper(scanner);
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.err.println("Enter a valid option");
            }
        }
    }
}
