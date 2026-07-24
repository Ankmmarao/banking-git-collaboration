package com.iispl.utility;

import com.iispl.model.Product;

public class ProductService {
	
	public static Product createProduct() {
		Product product =new Product("8Q13","LapTop");
		return product;
	}
	public static void displaydata(Product product) {
		System.out.println(product.getProductcode());
		System.out.println(product.getProductname());
	}

}
