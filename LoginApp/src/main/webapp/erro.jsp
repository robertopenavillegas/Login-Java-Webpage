<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Erro de Login</title>
    <style>
        body { font-family: Arial, sans-serif; display: flex; justify-content: center;
               align-items: center; height: 100vh; margin: 0; background: #f0f2f5; }
        .card { background: white; padding: 40px; border-radius: 10px;
                box-shadow: 0 2px 10px rgba(0,0,0,.1); text-align: center; width: 360px; }
        h2 { color: #dc3545; }
        p  { color: #555; }
        a  { display: inline-block; margin-top: 20px; padding: 10px 24px;
             background: #007bff; color: white; border-radius: 6px;
             text-decoration: none; }
        a:hover { background: #0056b3; }
    </style>
</head>
<body>
    <div class="card">
        <h2>❌ Credenciais inválidas</h2>
        <p>Email ou senha incorretos. Tente novamente.</p>
        <a href="login.jsp">← Voltar ao Login</a>
    </div>
</body>
</html>