package com.service;

import java.util.Optional;

import com.entity.ProductItems;

public interface ProductService {
 
	public void addProduct();
	
	public void getAllProducts();
	
	public Optional<ProductItems> getProductById(int id);
	
	public ProductItems updateProduct(int id, String prodName, double prodPrice, int size);
	
	public void removeProduct(int id);
}
