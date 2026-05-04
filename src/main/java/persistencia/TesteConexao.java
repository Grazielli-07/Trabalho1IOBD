package persistencia;
import persistencia.ConexaoPostgreSQL;
import java.sql.*;

import negocio.Aluno;

public class TesteConexao {
    public static void main(String[] args) {
        ConexaoPostgreSQL conexao = new ConexaoPostgreSQL();

        try (Connection conn = conexao.getConexao()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT 1");

            if (rs.next()) {
                System.out.println("Banco respondeu: " + rs.getInt(1));
            }
                AlunoDAO dao = new AlunoDAO();

            for (Aluno a : dao.listarTodos()) {
                System.out.println("Matricula: " + a.getMatricula());
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
