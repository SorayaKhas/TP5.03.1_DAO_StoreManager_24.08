package org.example;

import org.example.daos.DatabaseConnection;
import org.example.daos.ProductDao;
import org.example.daos.ProductDaoImpl;

import java.io.IOException;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        DatabaseConnection.getInstance();

        ProductDao dao = new ProductDaoImpl();
        ProductDao dao1 = new ProductDaoImpl();

        System.out.println("Press any button to exit...");
        System.in.read();
        //server.stop();
        System.out.println("H2 server stopped.");
    }
}