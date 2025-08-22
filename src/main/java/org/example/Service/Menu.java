package org.example.Service;

import java.sql.*;
import java.util.Scanner;

public class Menu {
    public void getMenu(){


        String url = "jdbc:mysql://localhost:3306/pizza";
        String DBusername = "root";
        String DBpassword = "root";


        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, DBusername, DBpassword);
            Scanner sc = new Scanner(System.in);

            String selectSQL3 = "SELECT * FROM  menu";
            Statement stmt = con.createStatement();
            ResultSet rs =stmt.executeQuery(selectSQL3);
            System.out.println("Order your Combo!!");
            while (rs.next()){
                System.out.println("Id "+rs.getInt("orderid")+
                        rs.getString("pizza")+
                        rs.getString("snack")+
                        rs.getString("drink"));
                        rs.getInt("Price");
            }

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

    }
}
