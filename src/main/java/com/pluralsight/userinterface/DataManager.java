package com.pluralsight.userinterface;

import com.pluralsight.model.Shipper;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DataManager {
    private DataSource dataSource;

    DataManager(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void insertShipper(Scanner scanner) {
        List<Shipper> shippers = new ArrayList<>();
        try{
            System.out.println("Enter a name: ");
            String name = scanner.nextLine();
            System.out.println("Enter a phone: ");
            String phone = scanner.nextLine();
            try(Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(
                        "INSERT INTO shippers (CompanyName, Phone) VALUES (?, ?)",
                        Statement.RETURN_GENERATED_KEYS)){
                preparedStatement.setString(1, name);
                preparedStatement.setString(2, phone);
                int rows = preparedStatement.executeUpdate();

                System.out.printf("Rows updated %d\n", rows);

                try(ResultSet keys = preparedStatement.getGeneratedKeys()){
                    if(keys.next()){
                        System.out.printf("Generated key: %d%n", keys.getInt(1));
                        shippers.add(new Shipper(keys.getInt(1), name, phone));
                        printId(shippers);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void printId(List<Shipper> shippers) {
        shippers.stream().
                map(Shipper::getId).forEach(System.out::println);
    }

    public void updatePhoneNumber(Scanner scanner){
        try{
            System.out.println("Enter the ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Enter the new phone number: ");
            String phone = scanner.nextLine();
            try(Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(
                        """
                                UPDATE shippers SET Phone = ? WHERE ShipperID = ?
                                """
                )){
                preparedStatement.setString(1, phone);
                preparedStatement.setInt(2, id);
                preparedStatement.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteShipper(Scanner scanner){
        try{
            int input;
            while(true) {
                System.out.println("Enter the ID of the shipper you want to delete:");
                input = scanner.nextInt();
                scanner.nextLine();
                if (input > 3) break;
                System.out.println("ID has to be greater than 3");
            }
                try(Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM shippers WHERE ShipperID = ?")){
                    preparedStatement.setInt(1, input);
                    int rows = preparedStatement.executeUpdate();
                    System.out.printf("Rows updated %d\n", rows);
                }
            }catch(Exception e) {
            e.printStackTrace();
        }
    }
}
