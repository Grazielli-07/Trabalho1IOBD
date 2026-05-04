package persistencia;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import negocio.*;


public class RequerimentoDAO {
    public List<Requerimento> listarTodos() throws SQLException{
        List<Requerimento> lista = new ArrayList<>();
        String  sql = "SELECT * FROM requerimento";

        Connection conn = new ConexaoPostgreSQL().getConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Requerimento requerimento = new Requerimento();
            requerimento.setId(rs.getInt("id"));
            requerimento.setStatus(rs.getString("status"));
            lista.add(requerimento);
        }
        conn.close();
        return lista;
    }
public Requerimento buscarPorId(int id) throws SQLException {

    String sql = """
        SELECT r.id, r.data_hora_abertura, r.status, r.observacao,
               u.nome AS nome_usuario,
               t.descricao AS tipo_descricao
        FROM requerimento r
        JOIN aluno a ON r.aluno_matricula = a.matricula
        JOIN usuario u ON a.usuario_id = u.id
        JOIN tipo_requerimento t ON r.tipo_requerimento_id = t.id
        WHERE r.id = ?
    """;

    Connection conn = new ConexaoPostgreSQL().getConexao();
    PreparedStatement stmt = conn.prepareStatement(sql);
    stmt.setInt(1, id);
    ResultSet rs = stmt.executeQuery();

    Requerimento requerimento = null;

    if (rs.next()) {
        requerimento = new Requerimento();

        requerimento.setId(rs.getInt("id"));
        requerimento.setStatus(rs.getString("status"));
        requerimento.setObservacao(rs.getString("observacao"));
        requerimento.setDataHoraAbertura(rs.getTimestamp("data_hora_abertura"));

        Usuario usuario = new Usuario();
        usuario.setNome(rs.getString("nome_usuario"));

        Aluno aluno = new Aluno();
        aluno.setUsuario(usuario);

        requerimento.setAluno(aluno);

        TipoRequerimento tipo = new TipoRequerimento();
        tipo.setDescricao(rs.getString("tipo_descricao"));

        requerimento.setTipoRequerimento(tipo);
    }

    conn.close();
    return requerimento;
}

    public List<Requerimento> listarPorAluno(String matricula) throws SQLException {
        List<Requerimento> lista = new ArrayList<>();
        String sql = """
            SELECT r.id, r.data_hora_abertura, r.status,
               t.descricao AS tipo_descricao
            FROM requerimento r
            JOIN tipo_requerimento t ON r.tipo_requerimento_id = t.id
            WHERE r.aluno_matricula = ?
            """;
        
        Connection conn = new ConexaoPostgreSQL().getConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, matricula);
        ResultSet rs = stmt.executeQuery();

    while (rs.next()) {
        Requerimento requerimento = new Requerimento();
        requerimento.setId(rs.getInt("id"));
        requerimento.setStatus(rs.getString("status"));
        requerimento.setDataHoraAbertura(rs.getTimestamp("data_hora_abertura"));
        TipoRequerimento tipoRequerimento = new TipoRequerimento();
        tipoRequerimento.setDescricao(rs.getString("tipo_descricao"));

        requerimento.setTipoRequerimento(tipoRequerimento);

        lista.add(requerimento);
    }
    conn.close();
    return lista;
}
        public void abrirRequerimento(String matricula, int tipoId, String observacao) throws SQLException {

        String sql = "INSERT INTO requerimento (aluno_matricula, tipo_requerimento_id, observacao) VALUES (?, ?, ?)";

        Connection conn = new ConexaoPostgreSQL().getConexao();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, matricula);
        stmt.setInt(2, tipoId);
        stmt.setString(3, observacao);

        stmt.executeUpdate();

        conn.close();
    
    }
}




