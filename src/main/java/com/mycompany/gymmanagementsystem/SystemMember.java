package com.mycompany.gymmanagementsystem;
import java.util.*;

public class SystemMember extends SystemPerson {
	private String memberID;
	private String gender;
	private String membershipType;
	private String email;
	private String registerDate;
	private String payDate;
	private SystemTrainer trainer;
	private String trainerName;
	private int payAmount;
	private List<SystemPayment> paymentList;
	
	public SystemMember(String memberID)
	{
		super("", "", "", "");
		this.memberID = memberID;
	}

	public SystemMember(String memberID, String sSID, String name, String gender, String phone, String email, String address, int payAmount, String membershipType, String registerDate, String trainerName, String payDate) {
		super(sSID, name, phone, address);
		// TODO Auto-generated constructor stub
		this.gender = gender;
		this.memberID = memberID;
		this.membershipType = membershipType;
		this.email = email;
		this.registerDate = registerDate;
		this.payDate = payDate;
		this.trainer = trainer;
		this.payAmount = payAmount;
		this.paymentList = new ArrayList<SystemPayment>();
	}
	public String getMemberID() {
		return memberID;
	}
	public void setMemberID(String memberID) {
		this.memberID = memberID;
	}
	public String getMembershipType() {
		return membershipType;
	}
	public void setMembershipType(String membershipType) {
		this.membershipType = membershipType;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getRegisterDate() {
		return registerDate;
	}
	public void setRegisterDate(String registerDate) {
		this.registerDate = registerDate;
	}
	public String getPayDate() {
		return payDate;
	}
	public void setPayDate(String payDate) {
		this.payDate = payDate;
	}
	public SystemTrainer getTrainer() {
		return trainer;
	}
	public void setTrainer(SystemTrainer trainer) {
		this.trainer = trainer;
	}
	public int getPayAmount() {
		return payAmount;
	}
	public void setPayAmount(int payAmount) {
		this.payAmount = payAmount;
	}
	public String getTrainerName() {
		return trainerName;
	}
	public void setTrainerName(String trainerName) {
		this.trainerName = trainerName;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
}
