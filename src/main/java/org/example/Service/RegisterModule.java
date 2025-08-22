package org.example.Service;

import org.example.dto.User;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class RegisterModule {

        public boolean Register (User user) {

            String url = "jdbc:mysql://localhost:3306/pizza";
            String DBusername = "root";
            String DBpassword = "root";

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                Connection con = DriverManager.getConnection(url, DBusername, DBpassword);
                Scanner sc = new Scanner(System.in);

                String selectSQL1 = "insert into custmer (username, password) values(?,?)";
                PreparedStatement pstm =con.prepareStatement(selectSQL1);
                pstm.setString(1,user.getUsename());
                pstm.setString(2,user.getPassword());
             pstm.executeUpdate();
              return true;


            } catch (Exception e) {

                throw new RuntimeException(e);

            }



        }
}
