package com.springMvcController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
//HANDLER INTERCEPTER
public class MyIntercepter implements HandlerInterceptor{

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		
		
		String name=request.getParameter("user");
		if(name.charAt(0)=='d'|| name.charAt(0)=='D')
		{
			response.setContentType("text/html");
		response.getWriter().print("<h1><b>invalid starting point dont accept d..</b></h1>");
			return false;
		}
			
		System.out.println("this is a prehandler mehthod....");
		
		return true;
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) throws Exception {
System.out.println("THIS IS POST HANDLER");
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
			throws Exception {
		// TODO Auto-generated method stub
		System.out.println("THIS IS A AFTER COMPETION...");
	}



	
	
}
