package org.example;

import org.example.Service.LoginModule;
import org.example.Service.Menu;
import org.example.Service.Order;
import org.example.Service.RegisterModule;
import org.example.dto.User;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean login = false;
        ArrayList<Integer> num = new ArrayList<>();

        Scanner sc = new Scanner(System.in);
        int i = 0;
        while (i < 3) {
            System.out.println("1.logging ");
            System.out.println("2. Guest logging  ");
            System.out.println("3.Register ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter the user name");
                    User user = new User();
                    sc.nextLine();
                    user.setUsename(sc.nextLine());
                    System.out.println("Enter password ");
                    user.setPassword(sc.nextLine());
                        LoginModule l = new LoginModule();
                    boolean checked = l.login(user);
                    if (checked) {
                        System.out.println("Login Successfully.....");
                        login =true;
                        i = 3;

                    }

                    break;
                case 2:
                    System.out.println("Guest login");
                    i = 3;
                    break;

                case 3:
                    System.out.println("Enterd the user name ");
                    User user1 = new User();
                    sc.nextLine();
                    user1.setUsename(sc.nextLine());

                    System.out.println("Enterd password");
                    user1.setPassword(sc.nextLine());
                    RegisterModule register = new RegisterModule();
                    boolean checked1 = register.Register(user1);
                    if (checked1) {
                        System.out.println("Registered Successfully.....");
                        break;
                    }

                    break;

                default:
                    System.out.println("invalid");
                    i++;

            }

        }
        while (true) {
            Menu m = new Menu();
            m.getMenu();

            System.out.println("What you want to order ");
            System.out.println("Enter order id");
            System.out.println("Press 0 to place order ");
            int a = sc.nextInt();
            if (a == 0) {
                System.out.println(num);
                Order order = new Order();
                double price =order.placeOrder(num);
            if (login){
                price = price*0.25;
                System.out.println("Login user discount 25% ");

            }
                System.out.println("Your total is " + price);

                return;


            }
            num.add(a);

        }

    }
}
