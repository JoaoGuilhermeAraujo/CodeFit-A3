import java.util.ArrayList;

// Reune os cadastros para que os tres perfis utilizem os mesmos dados.
// Os dados ficam guardados apenas enquanto o programa esta aberto.
public class Academia {
    private ArrayList<Usuario> usuarios = new ArrayList<Usuario>();
    private AlunoService alunos = new AlunoService();
    private InstrutorService instrutores = new InstrutorService();
    private PagamentoService pagamentos = new PagamentoService(alunos);
    private TreinoService treinos = new TreinoService(alunos, instrutores);

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public boolean cadastrarUsuario(String email, String senha, String perfil) {
        if (!validarEmail(email) || !textoValido(senha)) {
            return false;
        }
        if (perfil == null || (!perfil.equals("ADMINISTRADOR") && !perfil.equals("INSTRUTOR") && !perfil.equals("ALUNO"))) {
            return false;
        }
        if (!emailCompativelComPerfil(email, perfil)) {
            return false;
        }
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getEmail().equalsIgnoreCase(email)) {
                return false;
            }
        }
        int novoId = 1;
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getID() >= novoId) {
                novoId = usuarios.get(i).getID() + 1;
            }
        }
        usuarios.add(new Usuario(novoId, email, senha, perfil));
        return true;
    }

    // Um campo de texto precisa ter pelo menos um caractere diferente de espaco.
    public static boolean textoValido(String texto) {
        if (texto == null) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) > ' ') {
                return true;
            }
        }
        return false;
    }

    // Validacao simples: um @, texto antes e depois, e nenhum espaco.
    public static boolean validarEmail(String email) {
        if (email == null) {
            return false;
        }
        int arroba = 0;
        for (int i = 0; i < email.length(); i++) {
            if (email.charAt(i) <= ' ') {
                return false;
            }
            if (email.charAt(i) == '@') {
                arroba++;
                if (i == 0 || i == email.length() - 1) {
                    return false;
                }
            }
        }
        return arroba == 1;
    }

    // Permite o mesmo e-mail na conta e no cadastro da pessoa, mas nao em perfis diferentes.
    public boolean emailCompativelComPerfil(String email, String perfil) {
        if (!validarEmail(email)) {
            return false;
        }
        if (!perfil.equals("ALUNO") && alunos.pesquisarPorEmail(email) != null) {
            return false;
        }
        if (!perfil.equals("INSTRUTOR") && instrutores.pesquisarPorEmail(email) != null) {
            return false;
        }
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario usuario = usuarios.get(i);
            if (usuario.getEmail().equalsIgnoreCase(email) && !usuario.getPerfil().equals(perfil)) {
                return false;
            }
        }
        return true;
    }

    // Impede que a troca de e-mail use o login de outra pessoa.
    public boolean emailDisponivelParaAlteracao(String emailAntigo, String emailNovo, String perfil) {
        if (!emailCompativelComPerfil(emailNovo, perfil)) {
            return false;
        }
        for (int i = 0; i < usuarios.size(); i++) {
            String usado = usuarios.get(i).getEmail();
            if (usado.equalsIgnoreCase(emailNovo) && !usado.equalsIgnoreCase(emailAntigo)) {
                return false;
            }
        }
        return true;
    }

    // Atualiza o login quando o e-mail do aluno ou instrutor muda.
    public void atualizarEmailDoLogin(String emailAntigo, String emailNovo, String perfil) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getEmail().equalsIgnoreCase(emailAntigo)
                && usuarios.get(i).getPerfil().equals(perfil)) {
                usuarios.get(i).setEmail(emailNovo);
                return;
            }
        }
    }

    public AlunoService getAlunos() { return alunos; }
    public InstrutorService getInstrutores() { return instrutores; }
    public PagamentoService getPagamentos() { return pagamentos; }
    public TreinoService getTreinos() { return treinos; }
}
