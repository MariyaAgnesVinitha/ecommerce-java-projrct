package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;

import model.DBConnection;

public class ProductDAO {

    public void addProduct(int id, String name, int price) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO products VALUES (?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, price);

            ps.executeUpdate();

            System.out.println("Product Added to Database!");

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}