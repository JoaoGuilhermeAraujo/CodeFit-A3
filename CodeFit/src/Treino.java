import java.util.ArrayList;

// Treino associado a um aluno e a um instrutor ja cadastrados.
public class Treino {
    private int codigo;
    private Aluno aluno;
    private Instrutor instrutor;
    private String descricao;
    private ArrayList<String> exercicios;
    private int diasPorSemana;
    private boolean ativo;

    public Treino(int codigo, Aluno aluno, Instrutor instrutor, String descricao, ArrayList<String> exercicios, int diasPorSemana) {
        this.codigo = codigo;
        this.aluno = aluno;
        this.instrutor = instrutor;
        this.descricao = descricao;
        this.exercicios = exercicios;
        this.diasPorSemana = diasPorSemana;
        this.ativo = true;
    }

    public int getCodigo() { return codigo; }
    public Aluno getAluno() { return aluno; }
    public Instrutor getInstrutor() { return instrutor; }
    public boolean getAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    public String toString() {
        String situacao;
        if (ativo) {
            situacao = "Sim";
        } else {
            situacao = "Nao";
        }
        String texto = "Treino #" + codigo + " | Aluno: " + aluno.getNome() + " (#" + aluno.getMatricula()
            + ") | Instrutor: " + instrutor.getNome() + " | " + descricao
            + " | " + diasPorSemana + " dia(s)/semana | Ativo: " + situacao;

        // Mostra cada exercicio cadastrado no treino.
        texto = texto + "\n  Exercicios:";
        for (int i = 0; i < exercicios.size(); i++) {
            texto = texto + "\n  " + (i + 1) + " - " + exercicios.get(i);
        }
        return texto;
    }
}
