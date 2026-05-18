<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cadastro</title>
    <style>
        body { font-family: Arial, sans-serif; display: flex; justify-content: center;
               align-items: center; height: 100vh; margin: 0; background: #f0f2f5; }
        .card { background: white; padding: 40px; border-radius: 10px;
                box-shadow: 0 2px 10px rgba(0,0,0,.1); width: 360px; }
        h2 { text-align: center; margin-bottom: 24px; color: #333; }
        input { width: 100%; padding: 10px; margin-bottom: 16px;
                border: 1px solid #ccc; border-radius: 6px;
                box-sizing: border-box; font-size: 14px; }
        button { width: 100%; padding: 12px; background: #28a745; color: white;
                 border: none; border-radius: 6px; font-size: 16px; cursor: pointer; }
        button:hover { background: #1e7e34; }
        .erro { color: red; text-align: center; margin-bottom: 12px; }
        .link { text-align: center; margin-top: 16px; }
        a { color: #007bff; text-decoration: none; }
    </style>
</head>
<body>
    <div class="card">
        <h2>📝 Cadastro</h2>
        <% if (request.getAttribute("erro") != null) { %>
            <p class="erro">${erro}</p>
        <% } %>
        <form action="CadastroServlet" method="post">
            <input type="text"     name="nome"  placeholder="Nome completo"    required />
            <input type="email"    name="email" placeholder="E-mail"           required />
            <input type="password" name="senha" placeholder="Senha"            required />
            <button type="submit">Cadastrar</button>
        </form>
        <div class="link"><a href="login.jsp">Já tenho conta → Login</a></div>
    </div>
</body>
</html>