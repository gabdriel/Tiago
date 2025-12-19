package agenda;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    public static Connection getConexao() {
        try {
            Class.forName("org.postgresql.Driver");
            
            // Dados baseados nas suas imagens: banco agenda_contatos
            String url = "jdbc:postgresql://localhost:5432/agenda_contatos";
            String user = "postgres";
            String password = "root"; 
            
            return DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException e) {
            System.err.println("Erro: Driver JDBC não encontrado!");
            return null;
        } catch (SQLException e) {
            System.err.println("Erro de Conexão: " + e.getMessage());
            return null;
        }
    }
}