// Dados de um instrutor da academia.
public class Instrutor {
    private int codigo;
    private String nome;
    private String especialidade;
    private String email;
    private String telefone;
    private boolean ativo;

    public Instrutor(int codigo, String nome, String especialidade, String email, String telefone) {
        this.codigo = codigo;
        this.nome = nome;
        this.especialidade = especialidade;
        this.email = email;
        this.telefone = telefone;
        this.ativo = true;
    }

    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getEspecialidade() { return especialidade; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public boolean getAtivo() { return ativo; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public void setEmail(String email) { this.email = email; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    public String toString() {
        String situacao;
        if (ativo) {
            situacao = "Sim";
        } else {
            situacao = "Nao";
        }
        return "Instrutor #" + codigo + " | " + nome + " | " + especialidade
            + " | " + email + " | " + telefone + " | Ativo: " + situacao;
    }
}
