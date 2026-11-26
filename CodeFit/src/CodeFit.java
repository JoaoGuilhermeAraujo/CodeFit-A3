import java.util.ArrayList;
import java.util.Scanner;
import java.util.NoSuchElementException;

// Ponto de entrada do projeto da academia.
public class CodeFit {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Academia academia = new Academia();

        // CRIACAO DOS TRES USUARIOS/PERSONAS
        Usuario Ronaldo = new Usuario(1, "ronaldo@gmail.com", "BR1010", "ADMINISTRADOR");
        Usuario Felipe = new Usuario(3, "lipe01@gmail.com", "1234", "ALUNO");
        Usuario Talita = new Usuario(2, "tata@gmail.com", "5678", "INSTRUTOR");

        // CRIANDO A LISTA E ADICIONANDO OS USUARIOS
        ArrayList<Usuario> usuarios = academia.getUsuarios();
        usuarios.add(Ronaldo);
        usuarios.add(Talita);
        usuarios.add(Felipe);

        // Cadastros para mostrar os menus na banca.
        academia.getAlunos().cadastrar("Felipe", 20, "84999990000", "lipe01@gmail.com", "12345678901");
        academia.getInstrutores().cadastrar("Talita", "Musculação", "tata@gmail.com", "84999991111");

        try {
            int opcao = -1;
            while (opcao != 0) {
                System.out.println("\n=== ACADEMIA CODEFIT ===");
                System.out.println("1 - Entrar");
                System.out.println("0 - Encerrar");
                System.out.print("Escolha uma opção: ");
                opcao = Menu.lerInteiro(teclado);

                if (opcao == 1) {
                    // PROCESSO DE LOGIN
                    Usuario logado = fazerLogin(teclado, academia);
                    if (logado != null) {

                        // Mostra a parte do e-mail antes do @, se ele estiver presente.
                        String nome = logado.getEmail();
                        int posicao = nome.indexOf("@");
                        if (posicao > 0) {
                            nome = nome.substring(0, posicao);
                        }

                        System.out.println("Acesso permitido como " + logado.getPerfil() + "(A)!");
                        System.out.println("Bem-vindo(a), " + nome + "!");
                        Menu.menuPrincipal(teclado, logado, academia);
                    }
                } else if (opcao == 0) {
                    System.out.println("Programa encerrado!");
                    System.out.println("Continue com a CodeFit rumo ao seu objetivo.");
                } else {
                    System.out.println("Opcao invalida!");
                }
            }
        } catch (NoSuchElementException erro) {
            // Encerra sem erro se a entrada do terminal for fechada.
            System.out.println("Entrada encerrada. Programa encerrado!");
        }
        teclado.close();
    }

    private static Usuario fazerLogin(Scanner teclado, Academia academia) {
        int tentativas = 0;
        while (tentativas < 3) {
            System.out.println("");
            System.out.println("======= LOGIN COM E-MAIL =======");
            System.out.print("Digite seu e-mail: ");
            String email = teclado.nextLine();
            System.out.print("Digite sua senha: ");
            String senha = teclado.nextLine();

            // Login.login procura o usuario na lista de contas.
            Usuario logado = Login.login(academia.getUsuarios(), email, senha);
            if (logado != null) {

                // Apenas alunos e instrutores com cadastro ativo podem entrar.
                if (logado.getPerfil().equals("INSTRUTOR")) {
                    Instrutor instrutor = academia.getInstrutores().pesquisarPorEmail(logado.getEmail());

                    if (instrutor == null || !instrutor.getAtivo()) {
                        System.out.println("Acesso bloqueado: cadastro de instrutor nao encontrado ou inativo.");
                        return null;
                    }
                } else if (logado.getPerfil().equals("ALUNO")) {
                    Aluno aluno = academia.getAlunos().pesquisarPorEmail(logado.getEmail());

                    if (aluno == null || !aluno.getAtivo()) {
                        System.out.println("Acesso bloqueado: cadastro de aluno nao encontrado ou inativo.");
                        return null;
                    }
                }
                return logado;
            }

            tentativas++;
            System.out.println("Login ou senha invalidos.");
        }
        // Depois de tres tentativas, volta para a tela inicial.
        System.out.println("Limite de tentativas atingido. Voltando ao inicio.");
        return null;
    }
}
