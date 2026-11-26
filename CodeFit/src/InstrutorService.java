import java.util.ArrayList;

// Faz o cadastro, a consulta, a alteracao e a desativacao dos instrutores.
public class InstrutorService {
    private ArrayList<Instrutor> instrutores = new ArrayList<Instrutor>();
    private int proximoCodigo = 1;

    public boolean validar(String nome, String especialidade, String email, String telefone) {
        return Academia.textoValido(nome)
            && Academia.textoValido(especialidade)
            && Academia.validarEmail(email)
            && Academia.textoValido(telefone);
    }

    public Instrutor pesquisar(int codigo) {
        for (int i = 0; i < instrutores.size(); i++) {
            if (instrutores.get(i).getCodigo() == codigo) {
                return instrutores.get(i);
            }
        }
        return null;
    }

    public Instrutor pesquisarPorEmail(String email) {
        if (email == null) { return null; }
        for (int i = 0; i < instrutores.size(); i++) {
            if (instrutores.get(i).getEmail().equalsIgnoreCase(email)) {
                return instrutores.get(i);
            }
        }
        return null;
    }

    public boolean cadastrar(String nome, String especialidade, String email, String telefone) {
        if (!validar(nome, especialidade, email, telefone) || pesquisarPorEmail(email) != null) {
            return false;
        }
        instrutores.add(new Instrutor(proximoCodigo, nome, especialidade, email, telefone));
        proximoCodigo++;
        return true;
    }

    public boolean alterar(int codigo, String nome, String especialidade, String email, String telefone) {
        Instrutor atual = pesquisar(codigo);
        Instrutor mesmoEmail = pesquisarPorEmail(email);
        if (atual == null || !atual.getAtivo() || !validar(nome, especialidade, email, telefone)
            || (mesmoEmail != null && mesmoEmail != atual)) {
            return false;
        }
        atual.setNome(nome);
        atual.setEspecialidade(especialidade);
        atual.setEmail(email);
        atual.setTelefone(telefone);
        return true;
    }

    public boolean desativar(int codigo) {
        Instrutor instrutor = pesquisar(codigo);
        if (instrutor == null || !instrutor.getAtivo()) { return false; }
        instrutor.setAtivo(false);
        return true;
    }

    public void listar() {
        if (instrutores.size() == 0) {
            System.out.println("Nenhum instrutor cadastrado.");
        }
        for (int i = 0; i < instrutores.size(); i++) {
            System.out.println(instrutores.get(i));
        }
    }
}
