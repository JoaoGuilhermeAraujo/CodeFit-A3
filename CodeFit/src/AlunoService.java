import java.util.ArrayList;

// Guarda e gerencia os alunos enquanto o programa estiver aberto.
public class AlunoService {
    private ArrayList<Aluno> alunos = new ArrayList<Aluno>();
    private int proximaMatricula = 1;

    //Verifica se o cpf esta cadastrado
    public boolean cpfExiste(String cpf) {
        for (int i = 0; i < alunos.size(); i++) {
            if (alunos.get(i).getCpf().equals(cpf)) {
                return true;
            }
        }
        return false;
    }

    //Verifica se o Cpf possui 11 numeros
    public boolean validarCpf(String cpf) {
        if (cpf == null || cpf.length() != 11) {
            return false;
        }
        for (int i = 0; i < cpf.length(); i++) {
            if (cpf.charAt(i) < '0' || cpf.charAt(i) > '9') {
                return false;
            }
        }
        return true;
    }

    //Verificar os dados informados
    public boolean validarDados(String nome, int idade, String telefone, String email) {
        if (!Academia.textoValido(nome)) {
            return false;
        }
        if (idade <= 0 || idade > 120) {
            return false;
        }
        if (!Academia.textoValido(telefone)) {
            return false;
        }
        if (!Academia.validarEmail(email)) {
            return false;
        }
        return true;
    }

    //Cadastrar aluno 
    public boolean cadastrar(String nome, int idade, String telefone, String email, String cpf) {
        if (!validarDados(nome, idade, telefone, email)) {
            return false;
        }
        if (!validarCpf(cpf) || cpfExiste(cpf)) {
            return false;
        }
        if (pesquisarPorEmail(email) != null) { return false; }
        Aluno aluno = new Aluno(proximaMatricula, nome, idade, telefone, email, cpf);
        alunos.add(aluno);
        proximaMatricula++;
        return true;
    }

    // Listar alunos cadastrados
    public void listar() {
        if (alunos.size() == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        for (int i = 0; i < alunos.size(); i++) {
            mostrarAluno(alunos.get(i));
        }
    }

    // Lista apenas os dados necessarios para escolher um aluno no treino.
    public void listarAtivosParaTreino() {
        boolean encontrou = false;
        for (int i = 0; i < alunos.size(); i++) {
            Aluno aluno = alunos.get(i);
            if (aluno.getAtivo()) {
                System.out.println("Matricula: " + aluno.getMatricula() + " | Nome: " + aluno.getNome());
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum aluno ativo cadastrado.");
        }
    }

    public void mostrarAluno(Aluno aluno) {
        if (aluno == null) {
            System.out.println("Aluno nao encontrado.");
            return;
        }
        System.out.println("--------------------------");
        System.out.println("Matricula: " + aluno.getMatricula());
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Idade: " + aluno.getIdade());
        System.out.println("Telefone: " + aluno.getTelefone());
        System.out.println("Email: " + aluno.getEmail());
        System.out.println("CPF: " + aluno.getCpf());
        if (aluno.getAtivo()) {
            System.out.println("Ativo: Sim");
        } else {
            System.out.println("Ativo: Nao");
        }
    }

    //Pesquisar aluno pela matricula 
    public Aluno pesquisar(int matricula) {
        for (int i = 0; i < alunos.size(); i++) {
            if (alunos.get(i).getMatricula() == matricula) {
                return alunos.get(i);
            }
        }
        return null;
    }

    // Localiza o aluno pelo e-mail do usuario conectado (sem expor outros alunos).
    public Aluno pesquisarPorEmail(String email) {
        if (email == null) { return null; }
        for (int i = 0; i < alunos.size(); i++) {
            if (alunos.get(i).getEmail().equalsIgnoreCase(email)) {
                return alunos.get(i);
            }
        }
        return null;
    }

    //Alterar dados do aluno
    public boolean alterar(int matricula, String nome, int idade, String telefone, String email, String cpf) {
        Aluno encontrado = pesquisar(matricula);
        if (encontrado == null || !encontrado.getAtivo()) {
            return false;
        }
        if (!validarDados(nome, idade, telefone, email) || !validarCpf(cpf)) {
            return false;
        }
        // Impede que dois alunos compartilhem o mesmo login por e-mail.
        Aluno mesmoEmail = pesquisarPorEmail(email);
        if (mesmoEmail != null && mesmoEmail != encontrado) { return false; }
        //Impedir Cpf duplicado
        for (int i = 0; i < alunos.size(); i++) {
            if (alunos.get(i).getCpf().equals(cpf) && alunos.get(i).getMatricula() != matricula) {
                return false;
            }
        }
        encontrado.setNome(nome);
        encontrado.setIdade(idade);
        encontrado.setTelefone(telefone);
        encontrado.setEmail(email);
        encontrado.setCpf(cpf);
        return true;
    }

    //Desativar cadastro do aluno
    public boolean desativar(int matricula) {
        Aluno encontrado = pesquisar(matricula);
        if (encontrado == null || !encontrado.getAtivo()) {
            return false;
        }
        encontrado.setAtivo(false);
        return true;
    }
}
