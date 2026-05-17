package com.exemplo.servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.UUID;

@WebServlet(name = "SessionServlet", urlPatterns = {"/session"})
public class SessionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        
        Cookie[] cookies = request.getCookies();
        String userId = null;

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("usuario_id".equals(cookie.getName())) {
                    userId = cookie.getValue();
                    break;
                }
            }
        }

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>Controle de Sessão e Cookies (GET)</title></head>");
            out.println("<body>");
            out.println("<h1>Controle de Sessão via Cookies</h1>");

            if (userId != null) {
                out.println("<p>Bem-vindo de volta, usuário '<strong>" + userId + "</strong>'.</p>");
                out.println("<p>Seu cookie já estava armazenado no navegador!</p>");
            } else {
                userId = "Usuario_XPTO_" + UUID.randomUUID().toString().substring(0, 5);
                Cookie novoCookie = new Cookie("usuario_id", userId);
                novoCookie.setMaxAge(60 * 60 * 24);
                response.addCookie(novoCookie);
                
                out.println("<p>Olá! Você é um novo visitante.</p>");
                out.println("<p>Um cookie identificando você como '<strong>" + userId + "</strong>' acabou de ser criado.</p>");
                out.println("<p>Recarregue esta página ou volte mais tarde para ver a mensagem de boas-vindas.</p>");
            }
            
            out.println("<br><a href=\"session\">Recarregar Página</a> | <a href=\"index.html\">Voltar</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
