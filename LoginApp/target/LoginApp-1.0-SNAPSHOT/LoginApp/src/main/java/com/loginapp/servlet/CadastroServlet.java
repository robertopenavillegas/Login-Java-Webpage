package com.loginapp.servlet;

import com.loginapp.dao.UsuarioDAO;
import com.loginapp.model.Usuario;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/CadastroServlet")
public class CadastroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nome  = request.getParameter("nome");
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        System.out.println("[Servlet] Recebido cadastro - nome=" + nome + " email=" + email);

        // Validação de campos vazios
        if (nome == null || nome.isBlank() ||
            email == null || email.isBlank() ||
            senha == null || senha.isBlank()) {

            request.setAttribute("erro", "Preencha todos os campos.");
            request.getRequestDispatcher("cadastro.jsp").forward(request, response);
            return;
        }

        UsuarioDAO dao = new UsuarioDAO();

        // Verifica email duplicado
        if (dao.emailExiste(email)) {
            request.setAttribute("erro", "Este e-mail já está cadastrado. Use outro ou faça login.");
            request.getRequestDispatcher("cadastro.jsp").forward(request, response);
            return;
        }

        // Tenta cadastrar
        Usuario usuario = new Usuario(nome, email, senha);
        boolean sucesso = dao.cadastrar(usuario);

        if (sucesso) {
            request.setAttribute("msg", "Cadastro realizado com sucesso! Faça seu login.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            request.setAttribute("erro", "Falha ao salvar no banco de dados. Verifique o console do NetBeans.");
            request.getRequestDispatcher("cadastro.jsp").forward(request, response);
        }
    }
}