package com.rdec.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.rdec.database.DatabaseConnection;

/**
 * Servlet implementation class VerifyOtpServlet
 */
@WebServlet("/VerifyOtpServlet")
public class VerifyOtpServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public VerifyOtpServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String OTP_entered = request.getParameter("otp_entered");
		
		HttpSession session = request.getSession(false);//this does not  new session
		int sentOTP = (int)session.getAttribute("sentOTP_key");
		String userEmail = (String) session.getAttribute("userEmail");
//		String userPhone = (String)session.getAttribute("userPhone");
		
		
		if(Integer.parseInt(OTP_entered) ==  sentOTP) {
			if(DatabaseConnection.verifyUser(userEmail))
			{
				response.sendRedirect("Login_page.html");
				System.out.println("Verification success");
			}
//			
//			
		}else {
			System.out.println("Verification failed");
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
