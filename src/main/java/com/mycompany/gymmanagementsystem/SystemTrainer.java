package com.mycompany.gymmanagementsystem;
import java.util.*;

public class SystemTrainer extends SystemPerson {
	private String trainerID;
	private int age;
	private String joinDate;
	private List<SystemMember> memberList;
	
	public SystemTrainer(String trainerID) {
		super(null, null, null, null);
		this.trainerID = trainerID;
	}
	
	public SystemTrainer(String trainerID, String sSID, String name, int age, String address, String joinDate, String phone) {
        super(sSID, name, phone, address);
        // TODO Auto-generated constructor stub
        this.trainerID = trainerID;
        this.age = age;
        this.joinDate = joinDate;
    }

	public String getTrainerID() {
		return trainerID;
	}

	public void setTrainerID(String trainerID) {
		this.trainerID = trainerID;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getJoinDate() {
		return joinDate;
	}

	public void setJoinDate(String joinDate) {
		this.joinDate = joinDate;
	}

}
