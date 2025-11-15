package com.rdec.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.rdec.database.DatabaseConnection;
import com.rdec.helper.EmailOtp;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
 
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String fname = request.getParameter("firstname_key");
		String lname = request.getParameter("lastname_key");
		String email = request.getParameter("email_key");
		String mobileNo = request.getParameter("mobileno_key");
		String password = request.getParameter("password");
//		String mobileNo = request.getParameter("");
		
		boolean DataSavedStatus = DatabaseConnection.insertUserData(fname,lname,Integer.parseInt(mobileNo), email,password);
		
		if(DataSavedStatus) {
		//this is defined in helper folder in EmailOtp.java file. It sends an OTP
			int O = (int)(Math.random()*900000)+100000;
			boolean OTPSentStatus = EmailOtp.sendRegisterOTP(email,fname,O);
			
			if(OTPSentStatus) {
				HttpSession session = request.getSession();
				session.setAttribute("sentOTP_key", O);
				session.setAttribute("userEmail", email);
//				session.setAttribute("userPhone", mobileNo);
				//in below html page u have to enter OTP 
				
				response.sendRedirect("verifyOtp_page.html");
				
			}else {
				System.out.println("OTP SENT FAIL");
			}
		}else {
			System.out.println("Data save FAIL");

		}
		
		
//		userDetails obj = new userDetails();
//		

//		
//		//add condition if passowrd is correct and rediect it to login.html -> then after correct login details. send it to logout.html
//		
//		
//		obj.Name = name;
//		obj.Rollno = roll;
//		
//		System.out.println(name+" --"+roll);
//		
////		if(name.equals("admin@rdec.in")) {
////			response.sendRedirect("Login_page.html");
////		}
//		response.sendRedirect("Login_page.html");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
