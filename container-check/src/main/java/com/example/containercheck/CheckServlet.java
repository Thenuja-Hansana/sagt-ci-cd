package com.example.containercheck;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/** Web page: /check?number=CSQU3054383  →  VALID or INVALID */
@WebServlet("/check")
public class CheckServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/plain;charset=UTF-8");
        String number = req.getParameter("number");

        if (number == null || number.trim().isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().println("Usage: /check?number=CSQU3054383");
            return;
        }
        resp.getWriter().println(ContainerNumber.isValid(number) ? "VALID" : "INVALID");
    }
}
