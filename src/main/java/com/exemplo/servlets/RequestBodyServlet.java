package com.exemplo.servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "RequestBodyServlet", urlPatterns = {"/request-body"})
public class RequestBodyServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        
        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String mensagem = request.getParameter("mensagem");

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Manipulação de Corpo de Requisição (POST)</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Corpo da Requisição Processado (POST)</h1>");
            
            out.println("<h2>Dados Recebidos:</h2>");
            out.println("<ul>");
            out.println("<li><strong>Nome:</strong> " + (nome != null ? nome : "Não informado") + "</li>");
            out.println("<li><strong>E-mail:</strong> " + (email != null ? email : "Não informado") + "</li>");
            out.println("<li><strong>Mensagem:</strong> " + (mensagem != null ? mensagem : "Não informado") + "</li>");
            out.println("</ul>");
            
            out.println("<br><a href=\"index.html\">Voltar</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
