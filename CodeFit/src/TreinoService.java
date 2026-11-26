import java.util.ArrayList;

// Permite atribuir e consultar treinos usando alunos e instrutores existentes.
public class TreinoService {
    private ArrayList<Treino> treinos = new ArrayList<Treino>();
    private AlunoService alunos;
    private InstrutorService instrutores;
    private int proximoCodigo = 1;

    public TreinoService(AlunoService alunos, InstrutorService instrutores) {
        this.alunos = alunos;
        this.instrutores = instrutores;
    }

    public Treino cadastrar(int numeroAluno, int codigoInstrutor, String descricao, ArrayList<String> exercicios, int dias) {
        Aluno aluno = alunos.pesquisar(numeroAluno);
        Instrutor instrutor = instrutores.pesquisar(codigoInstrutor);
        if (aluno == null || !aluno.getAtivo() || instrutor == null || !instrutor.getAtivo()
            || !Academia.textoValido(descricao) || exercicios == null
            || exercicios.size() == 0 || dias < 1 || dias > 7) {
            return null;
        }
        // Os numeros sao validados no menu; aqui conferimos se os textos foram preenchidos.
        for (int i = 0; i < exercicios.size(); i++) {
            String exercicio = exercicios.get(i);
            if (!Academia.textoValido(exercicio)) {
                return null;
            }
        }
        Treino treino = new Treino(proximoCodigo, aluno, instrutor, descricao, exercicios, dias);
        treinos.add(treino);
        proximoCodigo++;
        return treino;
    }

    public Treino pesquisar(int codigo) {
        for (int i = 0; i < treinos.size(); i++) {
            if (treinos.get(i).getCodigo() == codigo) { return treinos.get(i); }
        }
        return null;
    }

    public boolean desativar(int codigo, Instrutor autorizado) {
        Treino treino = pesquisar(codigo);
        if (treino == null || !treino.getAtivo()) { return false; }
        // autorizado == null representa o administrador.
        if (autorizado != null && treino.getInstrutor() != autorizado) { return false; }
        treino.setAtivo(false);
        return true;
    }

    public void listar() {
        if (treinos.size() == 0) { System.out.println("Nenhum treino cadastrado."); }
        for (int i = 0; i < treinos.size(); i++) { System.out.println(treinos.get(i)); }
    }

    public void listarDoInstrutor(Instrutor instrutor) {
        boolean encontrou = false;
        for (int i = 0; i < treinos.size(); i++) {
            if (treinos.get(i).getInstrutor() == instrutor) {
                System.out.println(treinos.get(i));
                encontrou = true;
            }
        }
        if (!encontrou) { System.out.println("Nenhum treino vinculado a este instrutor."); }
    }

    public void listarDoAluno(Aluno aluno) {
        boolean encontrou = false;
        for (int i = 0; i < treinos.size(); i++) {
            if (treinos.get(i).getAluno() == aluno) {
                System.out.println(treinos.get(i));
                encontrou = true;
            }
        }
        if (!encontrou) { System.out.println("Nenhum treino vinculado a este aluno."); }
    }
}
