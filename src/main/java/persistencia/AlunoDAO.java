package persistencia;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import negocio.*;
public class AlunoDAO {
    public List<Aluno> listarTodos() throws SQLException{
        List<Aluno> lista = new ArrayList<>();

      String sql = """
        SELECT aluno.matricula, aluno.status,
           usuario.id as usuario_id, usuario.nome as nome_usuario,
           curso.id as curso_id, curso.nome as curso_nome
        FROM aluno
        JOIN usuario ON aluno.usuario_id = usuario.id
        JOIN curso ON aluno.curso_id = curso.id
        """;

        Connection conn = new ConexaoPostgreSQL().getConexao();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

      while (rs.next()) {

        Usuario usuario = new Usuario();
        usuario.setId(rs.getInt("usuario_id"));
        usuario.setNome(rs.getString("nome_usuario"));

        Curso curso = new Curso();
        curso.setId(rs.getInt("curso_id"));
        curso.setNome(rs.getString("curso_nome"));

        Aluno aluno = new Aluno();
        aluno.setMatricula(rs.getString("matricula"));
        aluno.setStatus(rs.getString("status"));

        aluno.setUsuario(usuario);
        aluno.setCurso(curso);

        lista.add(aluno);
}
        conn.close();
        return lista;
    }
    public Aluno buscarPorMatricula(String matricula) throws SQLException {
        String sql = "SELECT * FROM aluno WHERE matricula = ?";

        Connection conn = new ConexaoPostgreSQL().getConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, matricula);
        ResultSet rs = stmt.executeQuery();

        if(rs.next()){
            Aluno aluno = new Aluno();
            aluno.setMatricula(rs.getString("matricula"));
            aluno.setStatus(rs.getString("status"));
            conn.close();
            return aluno;
        }
        conn.close();
        return null;
    }
    public List<Aluno> listarPorCurso(int cursoId) throws SQLException {
        List<Aluno> lista = new ArrayList<>();
        String sql = "SELECT * FROM aluno WHERE curso_id = ?";

        Connection conn = new ConexaoPostgreSQL().getConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, cursoId);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Aluno aluno = new Aluno();
            aluno.setMatricula(rs.getString("matricula"));
            aluno.setStatus(rs.getString("status"));
            lista.add(aluno);
        }
        conn.close();
        return lista;
    }
}
