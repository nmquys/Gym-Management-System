package com.mycompany.gymmanagementsystem;

public class SystemSales {
	private String salesID;
	private String productID;
	private String productName;
	private int productPrice;
	private int totalSell;
	private String sellDate;
	
	public SystemSales(String salesID, String productID, String productName, int productPrice, int totalSell,
			String sellDate) {
		this.salesID = salesID;
		this.productID = productID;
		this.productName = productName;
		this.productPrice = productPrice;
		this.totalSell = totalSell;
		this.sellDate = sellDate;
	}

	public String getSalesID() {
		return salesID;
	}

	public void setSalesID(String salesID) {
		this.salesID = salesID;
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

	public int getTotalSell() {
		return totalSell;
	}

	public void setTotalSell(int totalSell) {
		this.totalSell = totalSell;
	}

	public String getSellDate() {
		return sellDate;
	}

	public void setSellDate(String sellDate) {
		this.sellDate = sellDate;
	}
	
	
}
