package com.kh.first.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/home.do") //Servlet == Http요청을 처리하는 Java클래스
public class RequestGetServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public RequestGetServlet() {
        super();
    }

    
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	  
		 request.setCharacterEncoding("UTF-8");

	        String userid = request.getParameter("userid");
	        String password = request.getParameter("password");

	        System.out.println(userid);
	        System.out.println(password);

	        response.setContentType("text/html;charset=UTF-8");

	        PrintWriter out = response.getWriter();

	        out.println("<h1>로그인 성공</h1>");
	        out.println("<p>" + userid + "님 환영합니다.</p>");
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
