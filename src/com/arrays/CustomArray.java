package com.arrays;

import java.util.Scanner;

/*
 * Write a program to store Product object in the array and find the product with help of id
 * */
record Product(Integer id, String name, double price) {
}

public class CustomArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the number of products : ");
            int size = sc.nextInt();

            // Array Declaration and initilization
            Product[] products = new Product[size];

            for (int i = 0; i < products.length; i++) {
                System.out.println("Enter Product id : ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Product Name : ");
                String name = sc.nextLine();

                System.out.println("Enter Product Price : ");
                double price = sc.nextDouble();
                // Taking the id , name , price as input in the array
                products[i] = new Product(id, name, price);
            }

            // Printing All the Custom Array elemets
            System.out.println("Printing the Products : ");
            for (Product prod : products) {
                System.out.println(prod);
            }
            // Finding the array elements based on the id
            System.out.println("Enter Product id to find the product is present or not : ");
            Integer idf = sc.nextInt();
            boolean isFound = false;
            // Printing the array element based on the entered id
            for (Product prod : products) {
                if (prod.id().equals(idf)) {
                    isFound = true;
                    System.out.println("Product is fount at id : " + idf);
                    System.out.println(prod);
                    break;
                }
            }
                // If Array element is not present
            if (!isFound) {
                System.err.println("Product is not present with id : " + idf);
            }
        }

    }
}