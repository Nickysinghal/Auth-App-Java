<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%
    	String userName = (String)session.getAttribute("userName");
    if(userName == null){
    	response.sendRedirect("login_page.html");
    }
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Main page</title>
<style>
* {
        margin: 0;
        padding: 0;
        font-family: "Poppins", sans-serif;
      }

      nav {
        position: sticky;
        top: 0;
        border: 1px solid black;
        background-color: #3f51b5;
      }
      nav ul li {
        list-style: none;
        display: inline;
        margin: 4px 8px;
        padding: 6px 10px;
      }
      ul {
        align-items: center;
    	display: flex;
        margin: 6px;
      }
      li a {
        text-decoration: none;
        color: white;
        font-size: 24px;
      }
      
	  li button {
	  	margin-left:70%;
	    background-color: #ff9800;
	    font-size: 15px;
	    padding: 7px;
	    border: none;
	    border-radius: 13px;
	    width:100px;
	  }
	  h1{
	    text-align:center;
	  }
</style>
</head>
<body>
	<nav>
        <ul>
          <li><a href="/">Attendence</a></li>
          <li><a href="/">Homework</a></li>
          <li><a href="/">Assignments</a></li>
          <li><button onclick="window.location.href='home.jsp'"> Log out</button></li>
        </ul>
     </nav>
<h1>Welcome! <%=userName %> to the Main jsp Page</h1>

</body>
</html>