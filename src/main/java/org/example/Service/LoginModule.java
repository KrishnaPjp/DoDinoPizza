package org.example.Service;

import org.example.dto.User;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class LoginModule {
   public boolean login (User user) {

        String url = "jdbc:mysql://localhost:3306/pizza";
        String DBusername = "root";
        String DBpassword = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, DBusername, DBpassword);
            Scanner sc = new Scanner(System.in);

            String selectSQL = "SELECT * FROM  custmer where username=? and password =?";
            PreparedStatement pstm =con.prepareStatement(selectSQL);
            pstm.setString(1,user.getUsename());
            pstm.setString(2,user.getPassword());
            ResultSet rs = pstm.executeQuery();
            if(rs.next()){
                return true;

            }


        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return false;

    }
}
