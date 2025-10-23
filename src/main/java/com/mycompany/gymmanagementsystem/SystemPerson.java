package com.mycompany.gymmanagementsystem;

public class SystemPerson {
	private String SSID;
	private String name;
	private String phone;
	private String address;
	public String getSSID() {
		return SSID;
	}
	public void setSSID(String sSID) {
		SSID = sSID;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

	public SystemPerson(String sSID, String name, String phone, String address) {
		SSID = sSID;
		this.name = name;
		this.phone = phone;
		this.address = address;
	}
}
