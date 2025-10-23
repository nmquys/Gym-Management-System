package com.mycompany.gymmanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Types;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import database.ConnectionProvider;

public class SystemGym {
	
	//Add a member
	public static int addMember(SystemMember member) {
			int check = 1;
			int searchid = 0;
		try{
            
            Connection connection = ConnectionProvider.getConnection();
            
            String checkSQL = "SELECT * FROM member WHERE SSID='"+member.getSSID()+"'";
            Statement checkSt = connection.createStatement();
            ResultSet checkResult = checkSt.executeQuery(checkSQL);
			if (checkResult.next()) {
				JOptionPane.showMessageDialog(null, "Member already exists!");
				check = 0;
				return 0;
			}
			
            String sql = "INSERT INTO member VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, member.getMemberID());
            statement.setString(2, member.getSSID());
            statement.setString(3, member.getName());
            statement.setString(4, member.getGender());
            statement.setString(5, member.getPhone());
            statement.setString(6, member.getEmail());
            statement.setString(7, member.getAddress());
            statement.setInt(8, member.getPayAmount());
            statement.setString(9, member.getMembershipType());
            statement.setString(10, member.getRegisterDate());
            statement.setString(11, member.getTrainerName());
            statement.setString(12, null);
            statement.executeUpdate();
            
            String sqlMember = "SELECT * FROM member where id='"+member.getMemberID()+"'";
            Statement memberSt = connection.createStatement();
            ResultSet result = memberSt.executeQuery(sqlMember);
            
            while (result.next()){
                
                searchid = 1;
                String payID = result.getString(1);
                String payName = result.getString(3);
                String payType = result.getString(9);
                Double payAmount = result.getDouble(8);
                
                String payDate = result.getString(12);
                
                
                PreparedStatement paymentSt = connection.prepareStatement("INSERT INTO payment (ID, memberName, memberType, amountPay) VALUES (?,?,?,?)");
                paymentSt.setString(1, payID);
                paymentSt.setString(2, payName);
                paymentSt.setString(3, payType);
                paymentSt.setDouble(4, payAmount);
                
                paymentSt.executeUpdate();
            }
            if(searchid == 0){
                JOptionPane.showMessageDialog(null, "Member ID does not exist!");
                check=0;
            }     
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error to save information","Error",JOptionPane.PLAIN_MESSAGE);
            e.printStackTrace();
            check = 0;
        }finally {
            	return check;
        }
	}
	
	//Update a member
	public static int updateMember(String ID, String memberType, String email, String phonenums, String addr, int payment, String trainer, String memberName) {
        int check = 1;
        try{
            
            String sqlMember = "UPDATE member SET name=?, phoneNum=?, email=?, address=?, amountPay=?, memberType=?, trainer=? WHERE ID=?";
            String sqlPayment = "UPDATE payment SET memberName=?, memberType=?, amountPay=? WHERE ID=?";
            Connection connection = ConnectionProvider.getConnection();
            
            PreparedStatement memberSt=connection.prepareStatement(sqlMember);
            PreparedStatement paymentSt=connection.prepareStatement(sqlPayment);
            
            memberSt.setString(1,memberName);
            memberSt.setString(2, phonenums);
            memberSt.setString(3, email);
            memberSt.setString(4, addr);
            memberSt.setInt(5, payment);
            memberSt.setString(6, memberType);
            memberSt.setString(7, trainer);
            memberSt.setString(8, ID);
            memberSt.executeUpdate();
            
            paymentSt.setString(1, memberName);
            paymentSt.setString(2, memberType);
            paymentSt.setDouble(3, payment);
            paymentSt.setString(4, ID);
            paymentSt.executeUpdate();
            
            
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
            e.printStackTrace();
		} finally {
			return 1;
		}
	}
	
	//Delete a member
	public static int deleteMember(String id) {
        int check = 1;
        try{
            String sqlMember = "DELETE FROM member WHERE ID='"+id+"'";
            String sqlPayment = "DELETE FROM payment WHERE ID='"+id+"'";
            
            Connection connection=ConnectionProvider.getConnection();
            Statement memberSt=connection.createStatement();
            Statement paymentSt=connection.createStatement();
                    
            memberSt.executeUpdate(sqlMember);
            paymentSt.executeUpdate(sqlPayment);
            
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
            e.printStackTrace();
        }finally {
        	return 1;
        }
	}
	
	//Search a member
	public static SystemMember searchMember(String id) {
		SystemMember member = new SystemMember("-1");
		try{
	           	
			   	String sql = "SELECT * FROM MEMBER WHERE id='"+id+"'";
			   	Connection connection = ConnectionProvider.getConnection();
			   	Statement statement = connection.createStatement();
			   	ResultSet result = statement.executeQuery(sql);
			   	while (result.next()){
			   		member.setMemberID(id);
			   		member.setSSID(result.getString(2));
			   		member.setName(result.getString(3));
			   		member.setGender(result.getString(4));
			   		member.setPhone(result.getString(5));
			   		member.setEmail(result.getString(6));
			   		member.setAddress(result.getString(7));
			   		member.setPayAmount(result.getInt(8));
			   		member.setMembershipType(result.getString(9));
			   		member.setRegisterDate(result.getString(10));
			   		member.setTrainerName(result.getString(11));
			   		member.setPayDate(result.getString(12));
			   	}
	            
			} catch (Exception e) {
				JOptionPane.showMessageDialog(null, e);
				e.printStackTrace();
			}
		return member;
	}
	
	//List all members
	public static ArrayList<SystemMember> listMembers() {
        ArrayList<SystemMember> members = new ArrayList<SystemMember>();
       
		try{
            
        	Connection connection = ConnectionProvider.getConnection();
            String sql = "SELECT * FROM member";
            Statement statement = connection.createStatement();
            ResultSet result = statement.executeQuery(sql);
			while (result.next()) {
				SystemMember member = new SystemMember(result.getString(1));
				member.setSSID(result.getString(2));
				member.setName(result.getString(3));
				member.setGender(result.getString(4));
				member.setPhone(result.getString(5));
				member.setEmail(result.getString(6));
				member.setAddress(result.getString(7));
				member.setPayAmount(result.getInt(8));
				member.setMembershipType(result.getString(9));
				member.setRegisterDate(result.getString(10));
				member.setTrainerName(result.getString(11));
				member.setPayDate(result.getString(12));
				members.add(member);
//				System.out.println(member.getMemberID());
//				for (SystemMember m : members) {
//					System.out.println(m.getMemberID());
//				}
//				System.out.println("__");
			}
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
            e.printStackTrace();
		} finally {
			
			return members;
		}
	}
	
	//List all trainers
	public static ArrayList<SystemTrainer> listTrainers() {
		ArrayList<SystemTrainer> trainers = new ArrayList<SystemTrainer>();
		try{
            String sql = "SELECT * FROM trainer";
            Connection connection = ConnectionProvider.getConnection();
            Statement statement = connection.createStatement();
            ResultSet result= statement.executeQuery(sql);
            while (result.next()){
            	SystemTrainer trainer = new SystemTrainer(result.getString(1));
            	trainer.setSSID(result.getString(2));
            	trainer.setName(result.getString(3));
            	trainer.setAge(result.getInt(4));
            	trainer.setAddress(result.getString(5));
            	trainer.setJoinDate(result.getString(6));
            	trainer.setPhone(result.getString(7));
            	
            	trainers.add(trainer);
            	
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
		} finally {
			return trainers;
		}
	}
	//Add a trainer
	public static int addTrainer(SystemTrainer trainer) {
		int check = 1;
		try {

			Connection connection = ConnectionProvider.getConnection();

			String checkSQL = "SELECT * FROM trainer WHERE SSID='" + trainer.getSSID() + "'";
			Statement checkSt = connection.createStatement();
			ResultSet checkResult = checkSt.executeQuery(checkSQL);
			if (checkResult.next()) {
				JOptionPane.showMessageDialog(null, "Trainer already exists!");
				check = 0;
				return 0;
			}

			String sql = "INSERT INTO trainer VALUES (?,?,?,?,?,?,?)";

			PreparedStatement statement = connection.prepareStatement(sql);
			statement.setString(1, trainer.getTrainerID());
			statement.setString(2, trainer.getSSID());
			statement.setString(3, trainer.getName());
			statement.setInt(4, trainer.getAge());
			statement.setString(5, trainer.getAddress());
			statement.setString(6, trainer.getJoinDate());
			statement.setString(7, trainer.getPhone());
			statement.executeUpdate();

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e);
			e.printStackTrace();
			check = 0;
		} finally {
			return check;
		}
	}
	
	//Search a trainer
	public static SystemTrainer searchTrainer(String id) {
		SystemTrainer trainer = new SystemTrainer("-1");
		try {

			String sql = "SELECT * FROM TRAINER WHERE id='" + id + "'";
			Connection connection = ConnectionProvider.getConnection();
			Statement statement = connection.createStatement();
			ResultSet result = statement.executeQuery(sql);
			while (result.next()) {
				trainer.setTrainerID(id);
				trainer.setSSID(result.getString(2));
				trainer.setName(result.getString(3));
				trainer.setAge(result.getInt(4));
				trainer.setAddress(result.getString(5));
				trainer.setJoinDate(result.getString(6));
				trainer.setPhone(result.getString(7));
			}

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e);
			e.printStackTrace();
		}
		return trainer;
	}
	
	//Update a trainer
	public static int updateTrainer(String ID, String SSID, String name, int age, String address, String joinDate, String phone) {
		int check = 1;
		try {
			String preUpdate = "SELECT * FROM trainer WHERE ID=?";
			String sql = "UPDATE trainer SET name=?, age=?, address=?, joinDate=?, mobile=? WHERE ID=?";
			String sqlTrainerMember = "UPDATE trainer JOIN member ON trainer.name = member.trainer SET trainer.name=?, trainer.age=?, trainer.address=?, trainer.joinDate=?, trainer.mobile=?, member.trainer=? WHERE trainer.id=?";
			Connection connection = ConnectionProvider.getConnection();
			PreparedStatement statement = connection.prepareStatement(preUpdate);
			statement.setString(1, ID);
			ResultSet rs = statement.executeQuery();
			if(!rs.isBeforeFirst()){
				check=-1;
            	return -1;
			} else {
				while(rs.next()) {
					//System.out.println(rs.getString(2) + " " + SSID);
					if(!rs.getString(2).equals(SSID)) {
						check=0;
						return 0;
					}
				}
			}
			
			statement = connection.prepareStatement(sql);
			statement.setString(1, name);
			statement.setInt(2, age);
			statement.setString(3, address);
			statement.setString(4, joinDate);
			statement.setString(5, phone);
			statement.setString(6, ID);
			statement.executeUpdate();	
			
			PreparedStatement statementTrainerMember = connection.prepareStatement(sqlTrainerMember);
			
			statement.setString(1, name);
			statement.setInt(2, age);
			statement.setString(3, address);
			statement.setString(4, joinDate);
			statement.setString(5, phone);
			statement.setString(6, ID);
			statement.executeUpdate();
			
			

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e);
			e.printStackTrace();
		} finally {
			return check;
		}
	}
	
	//Delete a trainer
	public static int deleteTrainer(String id) {
		int check = 1;
		try {
			String sql = "UPDATE trainer JOIN member ON trainer.name = member.trainer SET trainer.name=NULL, trainer.age=NULL, trainer.SSID=NULL, trainer.address=NULL, trainer.joinDate=NULL, trainer.mobile=NULL, member.trainer=NULL WHERE trainer.id ='"+id+"'";
			String sql2 = "DELETE FROM trainer WHERE ID='" + id + "'";
			
			Connection connection = ConnectionProvider.getConnection();
			
			PreparedStatement trainerSt=connection.prepareStatement(sql);
			PreparedStatement trainerSt2=connection.prepareStatement(sql2);

			
			trainerSt.executeUpdate(sql);
			
			trainerSt2.executeUpdate(sql2);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e);
			e.printStackTrace();
		} finally {
			return 1;
		}
	}
	
	//Add a product
	public static int addProduct(SystemProduct product) {
		int check = 1;
		try {
			    
			Connection connection = ConnectionProvider.getConnection();
            String sql = "INSERT INTO product VALUES (?,?,?,?,?,?,?,?,?,?)";
            
            
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, product.getProductID());
            statement.setString(2, product.getProductName());
            statement.setInt(3, product.getProductPrice());
            statement.setInt(4, product.getProductStock());
            statement.setString(5, product.getProductType());
            statement.setString(6, product.getProductCompany());
            statement.setString(7, product.getProductAddress());
            statement.setString(8, product.getProductEmail());
            statement.setString(9, product.getProductManudate());
            statement.setString(10, product.getProductExpdate());
            
            statement.executeUpdate();
            
            
            
		} catch (Exception e) {
			e.printStackTrace();
			check = 0;
		} finally {
			return check;
		}
	}
	
	//Sell a product
	public static int sellProduct(String id, int quantity, String date) {
		int check = 1;
		try {
			String sql = "SELECT * FROM product WHERE id='" + id + "'";
			Connection connection = ConnectionProvider.getConnection();
			Statement statement = connection.createStatement();
			ResultSet result = statement.executeQuery(sql);
			String name ="";
			int stock = 0;
			int price = 0;
			while(result.next()) {
				name = result.getString(2);
				stock = result.getInt(4);
				price = result.getInt(3);
			}
			
			String sql2 = "UPDATE product SET number=? WHERE id=?";
			PreparedStatement statement2 = connection.prepareStatement(sql2);
			statement2.setInt(1, stock - quantity);
			statement2.setString(2, id);
			statement2.executeUpdate();
				
			int ID = 1;
	        String sql3 = "SELECT MAX(ID) FROM sales";
	        Statement saleStatement = connection.createStatement();
	        ResultSet saleResult = statement.executeQuery(sql3);
	        while (saleResult.next()) {
				ID = saleResult.getInt(1) + 1;
			}
				
	        String sql4 = "INSERT INTO sales VALUES (?,?,?,?,?,?)";
			PreparedStatement salesSt=connection.prepareStatement(sql4);
			salesSt.setString(1, String.valueOf(ID));
			salesSt.setString(2, id);
			salesSt.setString(3, name);
			salesSt.setInt(4, price);
			salesSt.setInt(5, quantity * price);
			salesSt.setString(6, date);
			salesSt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
			check = 0;
		} finally {
			return check;
		}
	}
	
	//Delete a product
	public static int deleteProduct(String id) {
		int check = 1;
		try {
			String sql = "DELETE FROM product WHERE ID='" + id + "'";
			Connection connection = ConnectionProvider.getConnection();
			Statement statement = connection.createStatement();
			statement.executeUpdate(sql);
		} catch (Exception e) {
			e.printStackTrace();
			check = 0;
		} finally {
			return check;
		}
	}
	
	//Search a product
	public static SystemProduct searchProduct(String id) {
		SystemProduct product = new SystemProduct("-1");
		try {
			String sql = "SELECT * FROM product WHERE id='" + id + "'";
			Connection connection = ConnectionProvider.getConnection();
			Statement statement = connection.createStatement();
			ResultSet result = statement.executeQuery(sql);
			while (result.next()) {
				product.setProductID(id);
				product.setProductName(result.getString(2));
				product.setProductPrice(result.getInt(3));
				product.setProductStock(result.getInt(4));
				product.setProductType(result.getString(5));
				product.setProductCompany(result.getString(6));
				product.setProductAddress(result.getString(7));
				product.setProductEmail(result.getString(8));
				product.setProductManudate(result.getString(9));
				product.setProductExpdate(result.getString(10));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return product;
	}
	
	//List all products
	public static ArrayList<SystemProduct> listProducts() {
		ArrayList<SystemProduct> products = new ArrayList<SystemProduct>();
		try {
			String sql = "SELECT * FROM product";
			Connection connection = ConnectionProvider.getConnection();
			Statement statement = connection.createStatement();
			ResultSet result = statement.executeQuery(sql);
			while (result.next()) {
				SystemProduct product = new SystemProduct(result.getString(1));
				product.setProductName(result.getString(2));
				product.setProductPrice(result.getInt(3));
				product.setProductStock(result.getInt(4));
				product.setProductType(result.getString(5));
				product.setProductCompany(result.getString(6));
				product.setProductAddress(result.getString(7));
				product.setProductEmail(result.getString(8));
				product.setProductManudate(result.getString(9));
				product.setProductExpdate(result.getString(10));
				products.add(product);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return products;
		}
	}
	
}
