package com.mycompany.demoweb;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        String username = req.getParameter("username");
        if (username == null || username.isBlank()) {
            username = "ผู้ใช้ใหม่";
        }

        // ✅ เก็บชื่อผู้ใช้ไว้ใน session
        HttpSession session = req.getSession();
        session.setAttribute("username", username);

        // ส่งต่อไปหน้า welcome.jsp
        resp.sendRedirect("welcome.jsp");
    }
}
