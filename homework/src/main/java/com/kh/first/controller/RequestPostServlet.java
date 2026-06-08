package com.kh.first.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/post.do")
public class RequestPostServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public RequestPostServlet() {
        super();
     
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 request.setCharacterEncoding("UTF-8");

	     
	        String userid = request.getParameter("userid");
	        String password = request.getParameter("password");
	        String username = request.getParameter("username");

	   
	        System.out.println("아이디 : " + userid);
	        System.out.println("비밀번호 : " + password);
	        System.out.println("이름 : " + username);

	   
	        response.setContentType("text/html;charset=UTF-8");

	        PrintWriter out = response.getWriter();

	        out.println("<html>");
	        out.println("<body>");

	        out.println("<h1>회원가입 완료</h1>");
	        out.println("<hr>");

	        out.println("<p>아이디 : " + userid + "</p>");
	        out.println("<p>비밀번호 : " + password + "</p>");
	        out.println("<p>이름 : " + username + "</p>");

	        out.println("</body>");
	        out.println("</html>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
