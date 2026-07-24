package com.iispl.main;

import com.iispl.model.Product;
import com.iispl.utility.ProductService;

public class ProductMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Product product =ProductService.createProduct();
      ProductService.displaydata(product);
	}

}
