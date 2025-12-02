package com.pluralsight;

import com.pluralsight.userinterface.Screen;
import org.apache.commons.dbcp2.BasicDataSource;

import java.util.Scanner;

public class NorthwindShippers {
    public static void main(String[] args) {
        if(args.length != 2){
            System.out.println("Application needs two arguments to run.");
            System.exit(1);
        }
        String username = args[0];
        String password = args[1];
        Scanner scanner = new Scanner(System.in);

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        Screen screen = new Screen();
        screen.display(dataSource, scanner);
        scanner.close();
    }
}
