package com.loginapp.dao;

import com.loginapp.model.Usuario;
import com.mysql.cj.jdbc.AbandonedConnectionCleanupThread;
import java.sql.*;

public class UsuarioDAO {

private static final String URL  = "jdbc:mysql://localhost:3306/loginapp"
        + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
private static final String USER = "root";
private static final String PASS = ""; // ← XAMPP não tem senha por padrão

    static {
        // Registra shutdown hook para encerrar thread do MySQL corretamente
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            AbandonedConnectionCleanupThread.uncheckedShutdown();
        }));
    }

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL não encontrado", e);
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public boolean cadastrar(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nome, email, senha) VALUES (?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getSenha());

            int rows = ps.executeUpdate();
            System.out.println("[DAO] Linhas inseridas: " + rows);
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] ERRO cadastrar: " + e.getMessage());
            System.err.println("[DAO] SQLState : " + e.getSQLState());
            System.err.println("[DAO] ErrorCode: " + e.getErrorCode());
            e.printStackTrace();
            return false;
        }
    }

    public Usuario autenticar(String email, String senha) {
        String sql = "SELECT * FROM usuarios WHERE email = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String senhaBanco = rs.getString("senha");
                if (senha.equals(senhaBanco)) {
                    Usuario u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setNome(rs.getString("nome"));
                    u.setEmail(rs.getString("email"));
                    u.setSenha(senhaBanco);
                    return u;
                }
            }
        } catch (SQLException e) {
            System.err.println("[DAO] ERRO autenticar: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public boolean emailExiste(String email) {
        String sql = "SELECT id FROM usuarios WHERE email = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            System.err.println("[DAO] ERRO emailExiste: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}