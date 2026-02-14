package com.klu.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Order {
	private int orderId;
	private String CustomerName;
	private int quantity;
	@Autowired
	private Product product;
	public Order() {
		this.orderId=2005;
		this.CustomerName="Raghavan";
		this.quantity=3;
	}
	public void display() {
		System.out.println("Following are the order details");
		System.out.println("OrderId: "+orderId);
		System.out.println("CustomerName: "+CustomerName);
		System.out.println("Quantity: "+quantity);
		System.out.println("ProductId: "+product.getProductId());
		System.out.println("Product Name: "+product.getProductName());
		System.out.println("Price: "+product.getprice());
		System.out.println("Product Category: "+product.getcategory());
	}
}
