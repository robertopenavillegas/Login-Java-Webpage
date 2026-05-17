<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>LoginApp</title>
    <style>
        body { font-family: Arial, sans-serif; display: flex; justify-content: center;
               align-items: center; height: 100vh; margin: 0; background: #f0f2f5; }
        .box { text-align: center; background: white; padding: 40px;
               border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,.1); }
        a { display: inline-block; margin: 10px; padding: 12px 30px;
            background: #007bff; color: white; text-decoration: none;
            border-radius: 6px; font-size: 16px; }
        a:hover { background: #0056b3; }
        a.verde { background: #28a745; }
        a.verde:hover { background: #1e7e34; }
    </style>
</head>
<body>
    <div class="box">
        <h1>🔐 LoginApp</h1>
        <p>Bem-vindo! Escolha uma opção:</p>
        <a class="verde" href="cadastro.jsp">Cadastrar</a>
        <a href="login.jsp">Entrar</a>
    </div>
</body>
</html>