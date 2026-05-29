package main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ecommerce",
                    "root",
                    "mariyaagnes2006"
            );

            System.out.println("Database Connected!");

            int choice;

            do {

                System.out.println("\n===== E-COMMERCE SYSTEM =====");
                System.out.println("1. Customer Login");
                System.out.println("2. Admin Login");
                System.out.println("3. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    // ================= CUSTOMER LOGIN =================
                    case 1:

                        System.out.print("Enter Username: ");
                        String customerUser = sc.nextLine();

                        System.out.print("Enter Password: ");
                        String customerPass = sc.nextLine();

                        String customerQuery =
                                "SELECT * FROM users WHERE username=? AND password=?";

                        PreparedStatement cps =
                                con.prepareStatement(customerQuery);

                        cps.setString(1, customerUser);
                        cps.setString(2, customerPass);

                        ResultSet crs = cps.executeQuery();

                        if (crs.next()) {

                            System.out.println("\nCustomer Login Successful!");

                            int customerChoice;

                            do {

                                System.out.println("\n===== CUSTOMER MENU =====");
                                System.out.println("1. View Products");
                                System.out.println("2. Buy Product");
                                System.out.println("3. View My Orders");
                                System.out.println("4. Logout");

                                System.out.print("Enter Choice: ");
                                customerChoice = sc.nextInt();

                                switch (customerChoice) {

                                    // VIEW PRODUCTS
                                    case 1:

                                        String viewProducts = "SELECT * FROM products";
                                        PreparedStatement vps = con.prepareStatement(viewProducts);
                                        ResultSet prs = vps.executeQuery();

                                        System.out.println("\n===== PRODUCTS =====");

                                        while (prs.next()) {
                                            System.out.println(
                                                    prs.getInt("id") + "  " +
                                                            prs.getString("name") + "  Rs." +
                                                            prs.getInt("price")
                                            );
                                        }
                                        break;

                                    // BUY PRODUCT
                                    case 2:

                                        System.out.print("Enter Product ID: ");
                                        int pid = sc.nextInt();

                                        System.out.print("Enter Quantity: ");
                                        int qty = sc.nextInt();

                                        String productQuery =
                                                "SELECT * FROM products WHERE id=?";

                                        PreparedStatement pps =
                                                con.prepareStatement(productQuery);

                                        pps.setInt(1, pid);

                                        ResultSet productRs = pps.executeQuery();

                                        if (productRs.next()) {

                                            String pname = productRs.getString("name");
                                            int price = productRs.getInt("price");
                                            int total = price * qty;

                                            String orderQuery =
                                                    "INSERT INTO orders(customer_name, product_name, quantity, total) VALUES (?, ?, ?, ?)";

                                            PreparedStatement ops =
                                                    con.prepareStatement(orderQuery);

                                            ops.setString(1, customerUser);
                                            ops.setString(2, pname);
                                            ops.setInt(3, qty);
                                            ops.setInt(4, total);

                                            ops.executeUpdate();

                                            System.out.println("\nOrder Placed Successfully!");

                                        } else {
                                            System.out.println("Product Not Found!");
                                        }

                                        break;

                                    // VIEW MY ORDERS
                                    case 3:

                                        String myOrders =
                                                "SELECT * FROM orders WHERE customer_name=?";

                                        PreparedStatement mos =
                                                con.prepareStatement(myOrders);

                                        mos.setString(1, customerUser);

                                        ResultSet ors = mos.executeQuery();

                                        System.out.println("\n===== MY ORDERS =====");

                                        while (ors.next()) {

                                            System.out.println(
                                                    "Order ID : " + ors.getInt("order_id")
                                            );
                                            System.out.println(
                                                    "Product : " + ors.getString("product_name")
                                            );
                                            System.out.println(
                                                    "Quantity : " + ors.getInt("quantity")
                                            );
                                            System.out.println(
                                                    "Total : " + ors.getInt("total")
                                            );
                                            System.out.println();
                                        }

                                        break;

                                    case 4:
                                        System.out.println("Customer Logout!");
                                        break;

                                    default:
                                        System.out.println("Invalid Choice!");
                                }

                            } while (customerChoice != 4);

                        } else {
                            System.out.println("Invalid Login!");
                        }

                        break;

                    // ================= ADMIN LOGIN =================
                    case 2:

                        System.out.print("Enter Admin Username: ");
                        String adminUser = sc.nextLine();

                        System.out.print("Enter Admin Password: ");
                        String adminPass = sc.nextLine();

                        String adminQuery =
                                "SELECT * FROM users WHERE username=? AND password=?";

                        PreparedStatement aps =
                                con.prepareStatement(adminQuery);

                        aps.setString(1, adminUser);
                        aps.setString(2, adminPass);

                        ResultSet ars = aps.executeQuery();

                        if (ars.next()) {

                            System.out.println("\nAdmin Login Successful!");

                            int adminChoice;

                            do {

                                System.out.println("\n===== ADMIN MENU =====");
                                System.out.println("1. Add Product");
                                System.out.println("2. View Products");
                                System.out.println("3. Update Product");
                                System.out.println("4. Delete Product");
                                System.out.println("5. View Orders");
                                System.out.println("6. Logout");

                                System.out.print("Enter Choice: ");
                                adminChoice = sc.nextInt();

                                switch (adminChoice) {

                                    // ADD PRODUCT
                                    case 1:

                                        System.out.print("Enter Product ID: ");
                                        int id = sc.nextInt();
                                        sc.nextLine();

                                        System.out.print("Enter Product Name: ");
                                        String name = sc.nextLine();

                                        System.out.print("Enter Price: ");
                                        int price = sc.nextInt();

                                        String addQuery =
                                                "INSERT INTO products VALUES (?, ?, ?)";

                                        PreparedStatement addPs =
                                                con.prepareStatement(addQuery);

                                        addPs.setInt(1, id);
                                        addPs.setString(2, name);
                                        addPs.setInt(3, price);

                                        addPs.executeUpdate();

                                        System.out.println("Product Added!");
                                        break;

                                    // VIEW PRODUCTS
                                    case 2:

                                        String allProducts = "SELECT * FROM products";
                                        PreparedStatement apss =
                                                con.prepareStatement(allProducts);

                                        ResultSet aprs = apss.executeQuery();

                                        System.out.println("\n===== PRODUCTS =====");

                                        while (aprs.next()) {
                                            System.out.println(
                                                    aprs.getInt("id") + " " +
                                                            aprs.getString("name") + " Rs." +
                                                            aprs.getInt("price")
                                            );
                                        }
                                        break;

                                    // UPDATE PRODUCT
                                    case 3:

                                        System.out.print("Enter Product ID: ");
                                        int updateId = sc.nextInt();

                                        System.out.print("Enter New Price: ");
                                        int newPrice = sc.nextInt();

                                        String updateQuery =
                                                "UPDATE products SET price=? WHERE id=?";

                                        PreparedStatement ups =
                                                con.prepareStatement(updateQuery);

                                        ups.setInt(1, newPrice);
                                        ups.setInt(2, updateId);

                                        ups.executeUpdate();

                                        System.out.println("Product Updated!");
                                        break;

                                    // DELETE PRODUCT
                                    case 4:

                                        System.out.print("Enter Product ID: ");
                                        int deleteId = sc.nextInt();

                                        String deleteQuery =
                                                "DELETE FROM products WHERE id=?";

                                        PreparedStatement dps =
                                                con.prepareStatement(deleteQuery);

                                        dps.setInt(1, deleteId);
                                        dps.executeUpdate();

                                        System.out.println("Product Deleted!");
                                        break;

                                    // VIEW ORDERS
                                    case 5:

                                        String ordersQuery =
                                                "SELECT * FROM orders";

                                        PreparedStatement ops =
                                                con.prepareStatement(ordersQuery);

                                        ResultSet orderRs = ops.executeQuery();

                                        System.out.println("\n===== ALL ORDERS =====");

                                        while (orderRs.next()) {
                                            System.out.println(
                                                    orderRs.getString("customer_name") +
                                                            " bought " +
                                                            orderRs.getString("product_name") +
                                                            " Quantity: " +
                                                            orderRs.getInt("quantity") +
                                                            " Total: Rs." +
                                                            orderRs.getInt("total")
                                            );
                                        }

                                        break;

                                    case 6:
                                        System.out.println("Admin Logout!");
                                        break;

                                    default:
                                        System.out.println("Invalid Choice!");
                                }

                            } while (adminChoice != 6);

                        } else {
                            System.out.println("Invalid Login!");
                        }

                        break;

                    case 3:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 3);

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}