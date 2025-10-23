package com.mycompany.gymmanagementsystem;

public class SystemPayment {
	private String memberID;
	private String memberName;
	private String memberType;
	private int amountPay;
	private String payDate;
	private String dueDate;
	private int dateRemain;
	private String payStatus;
	
	public SystemPayment(String memberID, String memberName, String memberType, int amountPay, String payDate,
			String dueDate, int dateRemain, String payStatus) {
		this.memberID = memberID;
		this.memberName = memberName;
		this.memberType = memberType;
		this.amountPay = amountPay;
		this.payDate = payDate;
		this.dueDate = dueDate;
		this.dateRemain = dateRemain;
		this.payStatus = payStatus;
	}

	public String getMemberID() {
		return memberID;
	}

	public void setMemberID(String memberID) {
		this.memberID = memberID;
	}

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}

	public String getMemberType() {
		return memberType;
	}

	public void setMemberType(String memberType) {
		this.memberType = memberType;
	}

	public int getAmountPay() {
		return amountPay;
	}

	public void setAmountPay(int amountPay) {
		this.amountPay = amountPay;
	}

	public String getPayDate() {
		return payDate;
	}

	public void setPayDate(String payDate) {
		this.payDate = payDate;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public int getDateRemain() {
		return dateRemain;
	}

	public void setDateRemain(int dateRemain) {
		this.dateRemain = dateRemain;
	}

	public String getPayStatus() {
		return payStatus;
	}

	public void setPayStatus(String payStatus) {
		this.payStatus = payStatus;
	}
	
	
}
