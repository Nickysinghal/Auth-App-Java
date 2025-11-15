package com.rdec.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import shadow.org.bson.Document;

import java.io.IOException;

import com.rdec.database.DatabaseConnection;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		System.out.println("data received successfully");
		String email = request.getParameter("email_key");
		String password = request.getParameter("password_key");
		System.out.println("Your email Address is : " + email);
		System.out.println("Your Password is :" + password);
		
		Document loginUser = DatabaseConnection.loginUser(email);
		
		if(loginUser != null) {

			//this is just for learning purpose, this code will be updated as soon as we are done with database implement
			
			if(email.equals(loginUser.getString("userEmail"))&& password.equals(loginUser.getString("userPassword")) && loginUser.getBoolean("isVerified")) {
				//System.out.println("Email is valid");
				//response.sendRedirect("home_page.html");
				
				HttpSession session = request.getSession();
				String userName = loginUser.getString("firstName")+" "+ loginUser.getString("lastName");
				session.setAttribute("userName",userName); //Name is hardcoded
				response.sendRedirect("main_page.jsp");
				
			}else if(email.equals(loginUser.getString("userEmail"))&& password.equals(loginUser.getString("userPassword")) && !loginUser.getBoolean("isVerified")) {
				System.out.println("Account is not varified. please retry");
			}
			
			else {
				System.out.println("Password is invalid");
				response.sendRedirect("Login_page.html");
			}
		}else {
			System.out.println("No account found");
		}
		
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
