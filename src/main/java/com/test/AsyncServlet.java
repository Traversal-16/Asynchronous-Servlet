package com.test;

import java.io.IOException;
import java.util.concurrent.CompletableFuture;

import javax.servlet.AsyncContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns="/AsyncServlet",asyncSupported=true)
public class AsyncServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 AsyncContext asyncContext = request.startAsync();

	        // Run long task asynchronously
	        CompletableFuture.runAsync(() -> {
	            try {
	                Thread.sleep(3000); // simulate delay
	                asyncContext.getResponse().setContentType("text/html");
	                asyncContext.getResponse().getWriter().println(
	                        "<h2>Async Response Ready!</h2>"
	                );
	                asyncContext.complete(); // complete async processing
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        });
		
	}
}
