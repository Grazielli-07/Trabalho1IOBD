package negocio;
import java.util.Date;

public class Usuario {
    public int id;
    public String nome;
    private String email;
    private String cpf;
    private Date dataNascimento;
    private String cep;
    public String rua;
    public String complemento;
    private String nro;

    public Usuario() {}

    public Usuario(int id, String nome, String email, 
        String cpf, Date dataNascimento, String cep, 
        String rua, String complemento, String nro){
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.cep = cep;
        this.rua = rua;
        this.complemento = complemento;
        this.nro = nro;
        }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
        

}
