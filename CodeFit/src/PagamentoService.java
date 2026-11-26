import java.util.ArrayList;

// Registra pagamentos diretamente para alunos cadastrados.
public class PagamentoService {
    private ArrayList<Pagamento> pagamentos = new ArrayList<Pagamento>();
    private AlunoService alunos;
    private int proximoCodigo = 1;

    public PagamentoService(AlunoService alunos) {
        this.alunos = alunos;
    }

    public boolean registrar(int numeroAluno, int opcaoForma, double valor) {
        Aluno aluno = alunos.pesquisar(numeroAluno);
        // O valor precisa ser positivo e nao pode ser um numero exagerado.
        if (aluno == null || !aluno.getAtivo() || !(valor > 0 && valor <= 1000000)) {
            return false;
        }

        String forma = "";
        if (opcaoForma == 1) {
            forma = "Pix";
        } else if (opcaoForma == 2) {
            forma = "Cartao";
        } else if (opcaoForma == 3) {
            forma = "Boleto";
        } else {
            return false;
        }

        Pagamento pagamento = new Pagamento(proximoCodigo, aluno, valor, forma);
        pagamentos.add(pagamento);
        proximoCodigo++;
        return true;
    }

    public void listar() {
        if (pagamentos.size() == 0) {
            System.out.println("Nenhum pagamento registrado.");
            return;
        }
        for (int i = 0; i < pagamentos.size(); i++) {
            System.out.println(pagamentos.get(i));
        }
    }

    public void listarDoAluno(Aluno aluno) {
        boolean encontrou = false;
        for (int i = 0; i < pagamentos.size(); i++) {
            if (pagamentos.get(i).getAluno() == aluno) {
                System.out.println(pagamentos.get(i));
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum pagamento encontrado para este aluno.");
        }
    }
}
