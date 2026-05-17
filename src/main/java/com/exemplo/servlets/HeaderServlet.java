package com.exemplo.servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

@WebServlet(name = "HeaderServlet", urlPatterns = {"/headers"})
public class HeaderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Análise de Cabeçalhos (GET)</title>");            
            out.println("<style>body{font-family:sans-serif;} th,td{padding:8px; border:1px solid #ccc; text-align:left;} table{border-collapse:collapse; width:100%; max-width:800px;}</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Informações da Requisição HTTP</h1>");
            
            out.println("<p><strong>IP do Usuário:</strong> " + request.getRemoteAddr() + "</p>");
            out.println("<p><strong>Método HTTP:</strong> " + request.getMethod() + "</p>");
            out.println("<p><strong>Versão HTTP:</strong> " + request.getProtocol() + "</p>");
            
            out.println("<h2>Cabeçalhos Enviados:</h2>");
            out.println("<table>");
            out.println("<tr><th>Nome do Cabeçalho</th><th>Valor</th></tr>");
            
            Enumeration<String> headerNames = request.getHeaderNames();
            while (headerNames.hasMoreElements()) {
                String headerName = headerNames.nextElement();
                String headerValue = request.getHeader(headerName);
                out.println("<tr>");
                out.println("<td>" + headerName + "</td>");
                out.println("<td>" + headerValue + "</td>");
                out.println("</tr>");
            }
            
            out.println("</table>");
            out.println("<br><a href=\"index.html\">Voltar</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
