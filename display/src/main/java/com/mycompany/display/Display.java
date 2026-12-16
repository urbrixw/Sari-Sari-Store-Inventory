package com.mycompany.display;

import java.util.ArrayList;
import java.util.Scanner;

class Product {

    String name;
    double price;
    int stock;

    Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
}

public class Display {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> list = new ArrayList<>();

        list.add(new Product("Coke", 15.00, 10));
        list.add(new Product("Skyflakes", 8.00, 3));

        while (true) {
            System.out.println("\n1.Add  \n2.Search  \n3.Restock  \n4.Sell  \n5.View  \n6.Exit");
            System.out.print("Choose number: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 6) {
                break;
            }

            if (choice == 1) {
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Price: ");
                double price = sc.nextDouble();
                System.out.print("Stock: ");
                int stock = sc.nextInt();

                if (price < 0 || stock < 0) {
                    System.out.println("Invalid value!");
                } else {
                    list.add(new Product(name, price, stock));
                    System.out.println("Added!");
                }
            }

            if (choice == 2) {
                System.out.print("Search Product: ");
                String key = sc.nextLine();
                for (Product p : list) {
                    if (p.name.equalsIgnoreCase(key)) {
                        System.out.println(p.name + " | P" + p.price + " | Stock: " + p.stock);
                    }
                }
            }

            if (choice == 3) {
                System.out.print("restock: ");
                String key = sc.nextLine();
                for (Product p : list) {
                    if (p.name.equalsIgnoreCase(key)) {
                        System.out.print("Hwo many?: ");
                        int add = sc.nextInt();
                        p.stock = p.stock + add;
                        System.out.println("New stock: " + p.stock);
                    }
                }
            }

            if (choice == 4) {
                System.out.print("Sell: ");
                String key = sc.nextLine();
                for (Product p : list) {
                    if (p.name.equalsIgnoreCase(key)) {
                        System.out.print("How many?: ");
                        int sold = sc.nextInt();
                        if (sold > p.stock) {
                            System.out.println("Invalid! " + p.stock + " left.");
                        } else {
                            p.stock = p.stock - sold;
                            System.out.println("Sold! Stock left: " + p.stock);
                        }
                    }
                }
            }

            if (choice == 5) {
                for (Product p : list) {
                    System.out.println(p.name + " | P" + p.price + " | Stock: " + p.stock);
                    if (p.stock <= 5) {
                        System.out.println("  -> LOW STOCK! Nedd restock!");
                    }
                }
            }
        }
        System.out.println("Goodbye!");
        System.err.println("Mana mammmmmm?");
    }
}
