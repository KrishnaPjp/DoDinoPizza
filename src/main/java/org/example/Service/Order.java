package org.example.Service;

import java.sql.*;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Order {
    public int placeOrder(List<Integer> orders){
        int total = 0;


        String url = "jdbc:mysql://localhost:3306/pizza";
        String DBusername = "root";
        String DBpassword = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, DBusername, DBpassword);
            Scanner sc = new Scanner(System.in);


            for (int i =0;i<orders.size();i++) {
                int order = orders.get(i);

                String selectSQL4 = "SELECT price from  menu where  orderid=?";

                PreparedStatement pstm = con.prepareStatement(selectSQL4);
                pstm.setInt(1, order);
                ResultSet rs = pstm.executeQuery();
                if(rs.next()){
                    System.out.println(rs.getInt("price"));
                    total = total+rs.getInt("price");

                }


            }
            return total;
        } catch (Exception e) {

            throw new RuntimeException(e);

        }



    }
}
