package com.loginapp.servlet;

import com.loginapp.dao.UsuarioDAO;
import com.loginapp.model.Usuario;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cadastro")
public class CadastroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nome  = request.getParameter("nome").trim();
        String email = request.getParameter("email").trim();
        String senha = request.getParameter("senha").trim();

        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            request.setAttribute("erro", "Todos os campos são obrigatórios.");
            request.getRequestDispatcher("/cadastro.jsp").forward(request, response);
            return;
        }

        Usuario usuario = new Usuario(nome, email, senha);
        UsuarioDAO dao = new UsuarioDAO();

        if (dao.cadastrar(usuario)) {
            response.sendRedirect("login.jsp?cadastro=sucesso");
        } else {
            request.setAttribute("erro", "Erro ao cadastrar. Email já existe ou falha no banco.");
            request.getRequestDispatcher("/cadastro.jsp").forward(request, response);
        }
    }
}