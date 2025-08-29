package com.entity;

public class ProductItems {

	private int id;
	private String prodName;
	private double prodPrice;
	private int size;
	
	public ProductItems() {
	}

	public ProductItems(int id, String prodName, double prodPrice, int size) {
		super();
		this.id = id;
		this.prodName = prodName;
		this.prodPrice = prodPrice;
		this.size = size;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getProdName() {
		return prodName;
	}

	public void setProdName(String prodName) {
		this.prodName = prodName;
	}

	public double getProdPrice() {
		return prodPrice;
	}

	public void setProdPrice(double prodPrice) {
		this.prodPrice = prodPrice;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	@Override
	public String toString() {
		return "ProductItems [id=" + id + ", prodName=" + prodName + ", prodPrice=" + prodPrice + ", size=" + size
				+ "]";
	}
	
}
