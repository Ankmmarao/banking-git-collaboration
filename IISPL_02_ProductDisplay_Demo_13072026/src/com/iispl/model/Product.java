package com.iispl.model;

public class Product {
	
	
	private String productcode;
	private String productname;
	
	
	public Product(String productcode, String productname) {
		super();
		this.productcode = productcode;
		this.productname = productname;
	}

	public String getProductcode() {
		return productcode;
	}
	
	public void setProductcode(String productcode) {
		this.productcode = productcode;
	}
	
	
	public String getProductname() {
		return productname;
	}
	
	public void setProductname(String productname) {
		this.productname = productname;
	}
	
	
	

}
