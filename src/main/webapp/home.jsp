<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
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
        background-color: purple;
      }
      nav ul li {
        list-style: none;
        display: inline;
        margin: 4px 8px;
        padding: 6px 10px;
      }
      ul {
        margin: 6px;
      }
      li a {
        text-decoration: none;
        color: white;
        font-size: 24px;
      }
      
	  li button {
	  	margin-left:70%;
	    background-color: yellow;
	    font-size: 15px;
	    padding: 7px;
	    border: none;
	    border-radius: 13px;
	  }
	  h1{
	    text-align:center;
	  }
</style>
</head>
<body>
	
	
	<nav>
        <ul>
          <li><a href="/">Home</a></li>
          <li><a href="/">About</a></li>
          <li><button onclick="window.location.href='Login_page.html'">Login</button></li>
        </ul>
     </nav>
     <h1>Welcome to Our Auth App</h1>
     
	

</body>
</html>
