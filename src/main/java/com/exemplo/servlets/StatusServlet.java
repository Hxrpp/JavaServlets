package com.exemplo.servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "StatusServlet", urlPatterns = {"/status"})
public class StatusServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String codeParam = request.getParameter("code");
        int statusCode = 200;

        if (codeParam != null && !codeParam.isEmpty()) {
            try {
                statusCode = Integer.parseInt(codeParam);
            } catch (NumberFormatException e) {
            }
        }

        if (statusCode >= 400) {
            response.sendError(statusCode, "Erro forçado pelo usuário: Código " + statusCode);
            return;
        } else {
            response.setStatus(statusCode);
        }

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>Testes com Status HTTP (GET)</title></head>");
            out.println("<body>");
            out.println("<h1>Teste de Status HTTP</h1>");
            out.println("<p>O servidor respondeu com o código de status: <strong>" + statusCode + "</strong></p>");
            
            if (statusCode == 200) {
                out.println("<p>200 OK: Resposta normal.</p>");
            }
            
            out.println("<br><a href=\"index.html\">Voltar</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
