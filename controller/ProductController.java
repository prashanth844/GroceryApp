package com.controller;

import java.util.Scanner;


import com.entity.ProductItems;
import com.service.ProductService;
import com.serviceImpl.ProductServiceImpl;

public class ProductController {

    ProductService pr = new ProductServiceImpl();
    Scanner sc = new Scanner(System.in);

    public void execute() {
        int option;
        do {
            groceryList();
            System.out.print("Enter your option: ");
            while (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number");
                sc.next();
            }
            option = sc.nextInt();
            sc.nextLine(); 
            
            switch (option) {
                case 1:
                    pr.addProduct();
                    break;
                case 2:
                    pr.getAllProducts();
                    break;
                case 3:
                	System.out.println("enter your product id");
                	while(!sc.hasNext()) {
                		System.out.println("enter valid product!");
                		sc.next();
                	}
                	int id=sc.nextInt();
                	 pr.getProductById(id);
                	break;
                	
                case 4:
                	System.out.println("enter your product id");
                	int id1=sc.nextInt();
                	System.out.println("enter your product name");
                	String proName=sc.next();
                	System.out.println("enter your product prize");
                	double val=sc.nextDouble();
                	System.out.println("enter your product size");
                	int size=sc.nextInt();
                	ProductItems prod = new ProductItems(id1, proName, val, size);
				    System.out.println("updated product:"+prod);
                	break;
                	
                case 5:
                	System.out.println("enter your product id");
                	int num=sc.nextInt();
                	pr.removeProduct(num);
                	break;
                case 0:
                    System.out.println("Exiting Grocery List App");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (option != 0);
    }

    public static void groceryList() {
        System.out.println("Grocery List Menu:");
        System.out.println("1. Add Product");
        System.out.println("2. View All Products");
        System.out.println("3. get  Product by id");
        System.out.println("4 update the product");
        System.out.println("remove the product");
        System.out.println("0. Exit");
    }
}
