<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <style>
        body { font-family: Arial, sans-serif; display: flex; justify-content: center;
               align-items: center; height: 100vh; margin: 0; background: #f0f2f5; }
        .card { background: white; padding: 40px; border-radius: 10px;
                box-shadow: 0 2px 10px rgba(0,0,0,.1); width: 360px; }
        h2 { text-align: center; margin-bottom: 24px; color: #333; }
        input { width: 100%; padding: 10px; margin-bottom: 16px;
                border: 1px solid #ccc; border-radius: 6px;
                box-sizing: border-box; font-size: 14px; }
        button { width: 100%; padding: 12px; background: #007bff; color: white;
                 border: none; border-radius: 6px; font-size: 16px; cursor: pointer; }
        button:hover { background: #0056b3; }
        .sucesso { color: green; text-align: center; margin-bottom: 12px; }
        .link { text-align: center; margin-top: 16px; }
        a { color: #28a745; text-decoration: none; }
    </style>
</head>
<body>
    <div class="card">
        <h2>🔐 Login</h2>
        <% if ("sucesso".equals(request.getParameter("cadastro"))) { %>
            <p class="sucesso">✅ Cadastro realizado! Faça login.</p>
        <% } %>
        <form action="login" method="post">
            <input type="email"    name="email" placeholder="E-mail" required />
            <input type="password" name="senha" placeholder="Senha"  required />
            <button type="submit">Entrar</button>
        </form>
        <div class="link"><a href="cadastro.jsp">Não tenho conta → Cadastrar</a></div>
    </div>
</body>
</html>