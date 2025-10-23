package com.mycompany.gymmanagementsystem;
import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.GroupLayout.Alignment;
import java.awt.Font;
import javax.swing.LayoutStyle.ComponentPlacement;

import database.ConnectionProvider;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author quach
 */
public class changePassword extends javax.swing.JFrame {

  
    public changePassword() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        loginView = new javax.swing.JLabel();
        passwordField = new javax.swing.JPasswordField();
        passwordField.addKeyListener(new KeyAdapter() {
        	@Override
        	public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					confirmBtn.doClick();
				}
			}
        });
        
        
        confirmBtn = new javax.swing.JButton();
        
        showpasswordCheckBox = new javax.swing.JCheckBox();
        exitBtn = new javax.swing.JButton();
        
        showpasswordCheckBox_1 = new JCheckBox();
        showpasswordCheckBox_1.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		showpasswordCheckBoxActionPerformed1(e);
        	}
        });
        showpasswordCheckBox_1.setText("Show passwords");
        showpasswordCheckBox_1.setFont(new Font("Tahoma", Font.BOLD, 14));
        
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Log In ");
        setLocation(new java.awt.Point(0, 0));

        loginView.setBackground(new java.awt.Color(204, 204, 204));
        loginView.setFont(new Font("Tahoma", Font.BOLD, 30)); // NOI18N
        loginView.setText("CHANGE PASSWORD");

        passwordField.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        passwordField.setText("Enter password!");
        passwordField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                passwordFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                passwordFieldFocusLost(evt);
            }
        });
        
        passwordField_1 = new JPasswordField();
        passwordField_1.setText("Enter password!");
        passwordField_1.setFont(new Font("Tahoma", Font.BOLD, 14));
        passwordField_1.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                passwordFieldFocusGained1(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                passwordFieldFocusLost1(evt);
            }
        });
        
        
        confirmBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        confirmBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/loginicon.png"))); // NOI18N
        confirmBtn.setText("Confirm");
        confirmBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                confirmBtnActionPerformed(evt);
            }
        });
        
        
        
        showpasswordCheckBox.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        showpasswordCheckBox.setText("Show passwords");
        showpasswordCheckBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpasswordCheckBoxActionPerformed(evt);
            }
        });

        exitBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        exitBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/exiticon.png"))); // NOI18N
        exitBtn.setText("Exit");
        exitBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitBtnActionPerformed(evt);
            }
        });
        
        JLabel lblNewLabel = new JLabel("Current password:");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
        
        JLabel lblNewPassword = new JLabel("New password:");
        lblNewPassword.setFont(new Font("Tahoma", Font.BOLD, 15));
        
        
        
        

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        layout.setHorizontalGroup(
        	layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(layout.createSequentialGroup()
        			.addGroup(layout.createParallelGroup(Alignment.LEADING)
        				.addGroup(layout.createSequentialGroup()
        					.addGap(277)
        					.addComponent(showpasswordCheckBox))
        				.addGroup(layout.createSequentialGroup()
        					.addGap(277)
        					.addComponent(confirmBtn)
        					.addGap(57)
        					.addComponent(exitBtn, GroupLayout.PREFERRED_SIZE, 110, GroupLayout.PREFERRED_SIZE))
        				.addGroup(layout.createSequentialGroup()
        					.addGap(131)
        					.addGroup(layout.createParallelGroup(Alignment.LEADING)
        						.addGroup(layout.createSequentialGroup()
        							.addComponent(lblNewPassword)
        							.addGap(28)
        							.addComponent(passwordField, GroupLayout.PREFERRED_SIZE, 316, GroupLayout.PREFERRED_SIZE))
        						.addGroup(layout.createSequentialGroup()
        							.addComponent(lblNewLabel)
        							.addPreferredGap(ComponentPlacement.RELATED)
        							.addGroup(layout.createParallelGroup(Alignment.LEADING)
        								.addComponent(loginView)
        								.addComponent(passwordField_1, GroupLayout.PREFERRED_SIZE, 316, GroupLayout.PREFERRED_SIZE)
        								.addComponent(showpasswordCheckBox_1, GroupLayout.PREFERRED_SIZE, 145, GroupLayout.PREFERRED_SIZE))))))
        			.addContainerGap(160, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
        	layout.createParallelGroup(Alignment.LEADING)
        		.addGroup(layout.createSequentialGroup()
        			.addGap(88)
        			.addComponent(loginView, GroupLayout.PREFERRED_SIZE, 53, GroupLayout.PREFERRED_SIZE)
        			.addGap(64)
        			.addGroup(layout.createParallelGroup(Alignment.TRAILING)
        				.addComponent(lblNewLabel, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
        				.addComponent(passwordField_1, GroupLayout.PREFERRED_SIZE, 31, GroupLayout.PREFERRED_SIZE))
        			.addPreferredGap(ComponentPlacement.UNRELATED)
        			.addComponent(showpasswordCheckBox_1, GroupLayout.PREFERRED_SIZE, 25, GroupLayout.PREFERRED_SIZE)
        			.addGap(25)
        			.addGroup(layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(passwordField, GroupLayout.PREFERRED_SIZE, 31, GroupLayout.PREFERRED_SIZE)
        				.addComponent(lblNewPassword, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE))
        			.addGap(7)
        			.addComponent(showpasswordCheckBox)
        			.addGap(46)
        			.addGroup(layout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(confirmBtn)
        				.addComponent(exitBtn))
        			.addContainerGap(122, Short.MAX_VALUE))
        );
        getContentPane().setLayout(layout);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void showpasswordCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpasswordCheckBoxActionPerformed
        if (showpasswordCheckBox.isSelected()){
            passwordField.setEchoChar((char)0);
        }else{
            passwordField.setEchoChar('*');
        }
        
    }//GEN-LAST:event_showpasswordCheckBoxActionPerformed
    
    private void showpasswordCheckBoxActionPerformed1(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpasswordCheckBoxActionPerformed
        if (showpasswordCheckBox_1.isSelected()){
            passwordField_1.setEchoChar((char)0);
        }else{
            passwordField_1.setEchoChar('*');
        }
        
    }//GEN-LAST:event_showpasswordCheckBoxActionPerformed
    
	private void confirmBtnActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_confirmBtnActionPerformed
		String password = passwordField_1.getText();
		String password_1 = passwordField.getText();

		try {
			String sql = "SELECT * FROM account WHERE password = '" + password + "'";
			String sql_1 = "UPDATE account SET password = '" + password_1 + "' WHERE password = '" + password + "'";
			Connection connection = ConnectionProvider.getConnection();
            Statement st = connection.createStatement();
            ResultSet result= st.executeQuery(sql);
            Statement st1 = connection.createStatement();
            st1.executeUpdate(sql_1);
            
			
			if (!result.next()) {
				JOptionPane.showMessageDialog(null, "Current password is incorrect!");
			} else if (password.equals(password_1)) {
                JOptionPane.showMessageDialog(null, "New password must be different from the old password!");
			} else {
                JOptionPane.showMessageDialog(null, "Password is changed successfully!");
                this.setVisible(false);
                new login().setVisible(true);
            }
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Password is incorrect!");
			e.printStackTrace();
		}
	}// GEN-LAST:event_confirmBtnActionPerformed

    private void exitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitBtnActionPerformed
        int exit = JOptionPane.showConfirmDialog(null, "Do you want to exit!","Select",JOptionPane.YES_NO_CANCEL_OPTION);
        if (exit == 0){
            this.setVisible(false);
            new home().setVisible(true);
        }
    }//GEN-LAST:event_exitBtnActionPerformed

    private void passwordFieldFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_passwordFieldFocusGained
        
        if (passwordField.getText().equals("Enter password!")){
            passwordField.setText("");
        }
    }//GEN-LAST:event_passwordFieldFocusGained

    private void passwordFieldFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_passwordFieldFocusLost
        
        if (passwordField.getText().equals("")){
            passwordField.setText("Enter password!");
        }
    }//GEN-LAST:event_passwordFieldFocusLost
    
    private void passwordFieldFocusGained1(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_passwordFieldFocusGained
        
        if (passwordField_1.getText().equals("Enter password!")){
            passwordField_1.setText("");
        }
    }//GEN-LAST:event_passwordFieldFocusGained

    private void passwordFieldFocusLost1(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_passwordFieldFocusLost
        
        if (passwordField_1.getText().equals("")){
            passwordField_1.setText("Enter password!");
        }
    }//GEN-LAST:event_passwordFieldFocusLost

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new login().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton exitBtn;
    private javax.swing.JButton confirmBtn;
    private javax.swing.JLabel loginView;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JCheckBox showpasswordCheckBox;
    private javax.swing.JCheckBox showpasswordCheckBox_1;
    private JPasswordField passwordField_1;
}
