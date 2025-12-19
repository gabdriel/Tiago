package agenda;

import java.sql.*;
import java.util.ArrayList;

public class ContatoDAO {

    public void salvar(Contato contato) {
        String sql = "INSERT INTO contato (nome, numero, cidade, uf) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = Conexao.getConexao()) {
            if (conn == null) return;

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, contato.nome);
                stmt.setString(2, contato.numero);
                stmt.setString(3, contato.cidade);
                stmt.setString(4, contato.uf);
                stmt.executeUpdate();
                System.out.println("Contato salvo com sucesso!");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public ArrayList<Contato> listarTodos() {
        ArrayList<Contato> lista = new ArrayList<>();
        String sql = "SELECT * FROM contato";

        try (Connection conn = Conexao.getConexao()) {
            if (conn == null) return lista;

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    lista.add(new Contato(
                        rs.getString("nome"),
                        rs.getString("numero"),
                        rs.getString("cidade"),
                        rs.getString("uf")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar: " + e.getMessage());
        }
        return lista;
    }

    public ArrayList<Contato> listarPorUF(String ufBusca) {
        ArrayList<Contato> lista = new ArrayList<>();
        String sql = "SELECT * FROM contato WHERE UPPER(uf) = UPPER(?)";

        try (Connection conn = Conexao.getConexao()) {
            if (conn == null) return lista;

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, ufBusca);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    lista.add(new Contato(
                        rs.getString("nome"),
                        rs.getString("numero"),
                        rs.getString("cidade"),
                        rs.getString("uf")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao filtrar por UF: " + e.getMessage());
        }
        return lista;
    }
}