package negocio;
import java.sql.Timestamp;

public class Requerimento {
    private int id;
    private Aluno aluno;
    private Timestamp dataHoraAbertura;
    private Timestamp dataHoraEncerramento;
    private  String observacao;
    private String status;
    private TipoRequerimento tipoRequerimento;

    public Requerimento() {}

    public Requerimento(int id, Aluno aluno, Timestamp dataHoraAbertura, Timestamp dataHoraEncerramento, String observacao, String status, TipoRequerimento tipoRequerimento) {
        this.id = id;
        this.aluno = aluno;
        this.dataHoraAbertura = dataHoraAbertura;
        this.dataHoraEncerramento = dataHoraEncerramento;
        this.observacao = observacao;
        this.status = status;
        this.tipoRequerimento = tipoRequerimento;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Timestamp getDataHoraAbertura() {
        return dataHoraAbertura;
    }

    public void setDataHoraAbertura(Timestamp dataHoraAbertura) {
        this.dataHoraAbertura = dataHoraAbertura;
    }

    public Timestamp getDataHoraEncerramento() {
        return dataHoraEncerramento;
    }

    public void setDataHoraEncerramento(Timestamp dataHoraEncerramento) {
        this.dataHoraEncerramento = dataHoraEncerramento;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public TipoRequerimento getTipoRequerimento() {
        return tipoRequerimento;
    }

    public void setTipoRequerimento(TipoRequerimento tipoRequerimento) {
        this.tipoRequerimento = tipoRequerimento;
    }
}
