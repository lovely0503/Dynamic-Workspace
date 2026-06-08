package com.kh.el.controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.el.model.dto.Person;


@WebServlet("/el.do")
public class ElServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public ElServlet() {
        super();
      
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 만약 서블릿에서 응답할 데이터가 존재한다면!!!
		// JSP로 포워딩을 할때 request.setAttribute("name값","value값") -> forward~~~
		// request -> Servlet내장객체 / Scope객체
		
		// application / session / request / page
		
		/*
		 * 1. application scope : ServletContext
		 * 한 애플리케이션 당 딱 한개 존재하는 객체
		 * 이 영역에 데이터를 담으면 애플리케이션 전역에서 사용가능
		 * 
		 * 
		 * 2. session scope : HttpSession
		 * 하나의 브라우저 당, 한개 존재하는 객체
		 * 이 영역에 데이터를 담으면 JSP/Servlet단에서 사용가능
		 * 값이 한번 담기면 서버를 멈추거나, 세션을 비우거나, 브라우저가 닫히기 전까지는 계속사용 가능
		 * 
		 * 3.request scope : HttpServletRequest
		 * 요청 및 응답 시 매번 생성되는 객체
		 * 이 영역에 데이터를 담으면 해당 request를 포워딩 받는 응답 JSP에서만 사용가능(1회성)
		 * 
		 * 4. page scope : PageContext
		 * JSP페이지에서만 사용가능
		 * 
		 * => 위 객체들에 속성을 추가할때는 .setAttribute("name값", 벨류);
		 * 							.getAttribute("name값");
		 * 							.removeAttribute("name값");
		 * 
		 */
		//DB에서 작업한 요청 처리 결과
		//DTO(vo)한개, List<DTO>, int, String
		
		//requestScope
		request.setAttribute("classRoom","501강의장");
		request.setAttribute("student", new Person("홍길동",15,"한양"));
		
		// sessionScope
		HttpSession session = request.getSession();
		session.setAttribute("academy", "KH아카데미");
		session.setAttribute("lecture", new Person("고길동", 50,"마포"));
		
		
		//동일한 key
		request.setAttribute("key", "request Scope");
		request.setAttribute("key", "session Scope");
		
		
		//숫자
		request.setAttribute("small", 3);
		request.setAttribute("big", 10);
		
		//문자열
		request.setAttribute("strOne", "안녕");
		request.setAttribute("strTwo", new String("안녕"));
		
		
		//객체
		request.setAttribute("obj", new Person("콩쥐",20,"콩쥐네"));
		
		//리스트
		request.setAttribute("list", new ArrayList());
		
		
		//응답 뷰 배정 -> 포워딩
		request.getRequestDispatcher("/WEB-INF/views/01_el.jsp").forward(request, response);
		
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
