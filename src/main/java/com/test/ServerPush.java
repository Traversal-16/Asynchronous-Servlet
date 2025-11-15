package com.test;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.AsyncContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/InputOutput", asyncSupported = true)
public class ServerPush extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        response.setContentType("text/event-stream");
        response.setCharacterEncoding("UTF-8");

        // Start async context to keep response open
        AsyncContext asyncContext = request.startAsync();

        new Thread(() -> {
            try {
                PrintWriter out = asyncContext.getResponse().getWriter();
                for (int i = 1; i <= 100; i++) {
                    out.write("data: Message " + i + "\n\n"); // SSE format
                    out.flush();
                    Thread.sleep(2000);
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                asyncContext.complete(); // safely close the response
            }
        }).start();
    }
}
