package com.mycompany.gymmanagementsystem;

public class SystemProduct {
	private String productID;
	private String productName;
	private int productPrice;
	private int productStock;
	private String productType;
	private String productCompany;
	private String productAddress;
	private String productEmail;
	private String productManudate;
	private String productExpdate;

	public SystemProduct(String id) 
	{
		this.productID = id;
	}
	
	public SystemProduct(String productID, String productName, int productPrice, int productStock, String productType,
			String productCompany, String productAddress, String productEmail, String productManudate,
			String productExpdate) {
		this.productID = productID;
		this.productName = productName;
		this.productPrice = productPrice;
		this.productStock = productStock;
		this.productType = productType;
		this.productCompany = productCompany;
		this.productAddress = productAddress;
		this.productEmail = productEmail;
		this.productManudate = productManudate;
		this.productExpdate = productExpdate;
	}

	public String getProductID() {
		return productID;
	}

	public void setProductID(String productID) {
		this.productID = productID;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public int getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(int productPrice) {
		this.productPrice = productPrice;
	}

	public int getProductStock() {
		return productStock;
	}

	public void setProductStock(int productStock) {
		this.productStock = productStock;
	}

	public String getProductType() {
		return productType;
	}

	public void setProductType(String productType) {
		this.productType = productType;
	}

	public String getProductCompany() {
		return productCompany;
	}

	public void setProductCompany(String productCompany) {
		this.productCompany = productCompany;
	}

	public String getProductAddress() {
		return productAddress;
	}

	public void setProductAddress(String productAddress) {
		this.productAddress = productAddress;
	}

	public String getProductEmail() {
		return productEmail;
	}

	public void setProductEmail(String productEmail) {
		this.productEmail = productEmail;
	}

	public String getProductManudate() {
		return productManudate;
	}

	public void setProductManudate(String productManudate) {
		this.productManudate = productManudate;
	}

	public String getProductExpdate() {
		return productExpdate;
	}

	public void setProductExpdate(String productExpdate) {
		this.productExpdate = productExpdate;
	}
	
	
	
}
