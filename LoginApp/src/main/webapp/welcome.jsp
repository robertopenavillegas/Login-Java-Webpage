<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.loginapp.model.Usuario" %>
<%
    Usuario u = (Usuario) session.getAttribute("usuarioLogado");
    if (u == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Bem-vindo</title>
    <style>
        body { font-family: Arial, sans-serif; display: flex; justify-content: center;
               align-items: center; height: 100vh; margin: 0; background: #f0f2f5; }
        .card { background: white; padding: 40px; border-radius: 10px;
                box-shadow: 0 2px 10px rgba(0,0,0,.1); text-align: center; width: 380px; }
        h2 { color: #28a745; }
        p  { color: #555; font-size: 16px; }
        a  { display: inline-block; margin-top: 20px; padding: 10px 24px;
             background: #dc3545; color: white; border-radius: 6px;
             text-decoration: none; }
        a:hover { background: #b02a37; }
    </style>
</head>
<body>
    <div class="card">
        <h2>✅ Login realizado com sucesso!</h2>
        <p>Bem-vindo, <strong><%= u.getNome() %></strong>!</p>
        <p>Email: <strong><%= u.getEmail() %></strong></p>
        <a href="logout">Sair</a>
    </div>
</body>
</html>