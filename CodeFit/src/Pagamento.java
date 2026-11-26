// Guarda os dados de um pagamento simples feito por um aluno.
// Nao existe plano ou cobranca bancaria real neste projeto.
public class Pagamento {
    private int codigo;
    private Aluno aluno;
    private double valor;
    private String forma;

    public Pagamento(int codigo, Aluno aluno, double valor, String forma) {
        this.codigo = codigo;
        this.aluno = aluno;
        this.valor = valor;
        this.forma = forma;
    }

    public int getCodigo() { return codigo; }
    public Aluno getAluno() { return aluno; }
    public double getValor() { return valor; }
    public String getForma() { return forma; }

    public String toString() {
        return "Pagamento #" + codigo + " | Aluno: " + aluno.getNome()
            + " | Forma: " + forma + " | Valor: R$ " + valor;
    }
}
