package com.rdec.helper;

import java.util.Properties;

import jakarta.mail.Authenticator;

//import com.sun.net.httpserver.Authenticator;
//import com.sun.net.httpserver.HttpExchange;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class EmailOtp {
	public static int O;
//	public static void main(String s[]) {
//		O = (int)(Math.random()*900000)+100000;
//		EmailOtp.sendRegisterOTP("nickysinghal111@gmail.com","Nicky", O);
////		EmailOtp.verifyOTP(otp);
//	}
//	
	public static boolean sendRegisterOTP(String to,String userName,int OTP) {
		
		String senderEmail = "nickysinghal111@gmail.com";
		String senderPassword ="rsnikqtljcbmmccd";
		
		Properties emailProperties = new Properties();
		emailProperties.put("mail.smtp.host", "smtp.gmail.com");
		emailProperties.put("mail.smtp.port", "587");
		emailProperties.put("mail.smtp.auth", "true"); //if authentication is needed then true eg for yahoo
		emailProperties.put("mail.smtp.starttls.enable", "true");
		
		Authenticator emailAuth = new Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				// TODO Auto-generated method stub
				return new PasswordAuthentication(senderEmail, senderPassword);
			}
		};
		
		Session emailSession =  Session.getInstance(emailProperties, emailAuth);
		
		Message emailMsg = new MimeMessage(emailSession); 
		
		try {
			emailMsg.setFrom(new InternetAddress(senderEmail));
			emailMsg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
			emailMsg.setSubject("Welcome Onboard!");
			emailMsg.setText("Good Morning! "+userName+ ".\n\n"+
							"Thank you for registering in our App"+
							"Please use One Time PAssowrd(OTP)"+OTP+".\n\n"
							+"Please Do not share it with anyone"
							+"If you did not request, Please Ignore"+
							"Best Regards,\n"
							+"Nicky Singhal");
			Transport.send(emailMsg);
			System.out.println("Email Sent Success!");
			return true;
			
			
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			
			e.printStackTrace();
			System.out.println("Email Sent Fail!");
			return false;
			

		}
		//otp expiration
		//otp verification
		

	}
	
	public static boolean verifyOTP(String OTP) {
		System.out.print("\nEntered OTP "+ OTP);
		System.out.print("\nreal Otp "+ O);
		
		int real_otp = Integer.parseInt(OTP);
		
		if(real_otp==O) {
			System.out.print("\nYES OTP verified");
			return true;
		} 
		else {
			System.out.print("\nNO OTP is incorrect");
			return false;
		}
		
		
		
		
	}
}
