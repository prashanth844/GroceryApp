package com.serviceImpl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import com.entity.ProductItems;
import com.service.ProductService;

public class ProductServiceImpl implements ProductService {

	List<ProductItems> li = new ArrayList<ProductItems>();
	Scanner sc = new Scanner(System.in);

	@Override
	public void addProduct() {

		System.out.println("enter product id:");
		int id = sc.nextInt();
		System.out.println("enter productname:");
		String name = sc.next();
		System.out.println("enter product price:");
		double price = sc.nextDouble();
		System.out.println("enter product size");
		int size = sc.nextInt();

		ProductItems pr = new ProductItems(id, name, price, size);
		li.add(pr);
		System.out.println("product added successfully" + " " + pr);

	}

	@Override
	public void getAllProducts() {
		if (!li.isEmpty()) {
			System.out.println("\n📦 List of Products:");
			for (ProductItems p : li) {
				System.out.println(p);
			}
		} else {
			System.out.println(" No products available to show.");
		}
	}

	@Override
	public Optional<ProductItems> getProductById(int id) {
		return li.stream()
				.filter(x -> x.getId() == id)
				.peek(System.out::println)
				.findFirst();
	}

	@Override
	public ProductItems updateProduct(int id, String prodName, double prodPrice, int size) {
		for (ProductItems p : li) {
			if (p.getId() == id) {
				p.setProdName(prodName);
				p.setProdPrice(prodPrice);
				p.setSize(size);
				return p;
			}
		}
		return null;
	}
	
	@Override
	public void removeProduct(int id) {
	 Iterator<ProductItems> it = li.iterator();
	    while (it.hasNext()) {
	        ProductItems p = it.next();
	        if (p.getId() == id) {
	            it.remove(); 
	            System.out.println("Product removed: " + p);
	            return;
	        }
	    }
	    System.out.println("Product not found with id: " + id);
	}
}
