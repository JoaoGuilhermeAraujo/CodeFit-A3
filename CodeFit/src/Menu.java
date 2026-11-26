import java.util.Scanner;
import java.util.ArrayList;

// Todos os menus do programa ficam neste arquivo.
// Cada perfil tem as suas proprias opções.
public class Menu {

    public static void menuPrincipal(Scanner teclado, Usuario usuario, Academia academia) {
        if (usuario == null) {
            System.out.println("Faça o login primeiro.");
            return;
        }

        if (usuario.getPerfil().equals("ADMINISTRADOR")) {
            menuAdministrador(teclado, usuario, academia);
        } else if (usuario.getPerfil().equals("INSTRUTOR")) {
            Instrutor instrutor = academia.getInstrutores().pesquisarPorEmail(usuario.getEmail());
            if (instrutor == null || !instrutor.getAtivo()) {
                System.out.println("Acesso negado: instrutor sem cadastro ativo.");
                return;
            }
            menuInstrutor(teclado, usuario, academia);
        } else if (usuario.getPerfil().equals("ALUNO")) {
            Aluno aluno = academia.getAlunos().pesquisarPorEmail(usuario.getEmail());
            if (aluno == null || !aluno.getAtivo()) {
                System.out.println("Acesso negado: aluno sem cadastro ativo.");
                return;
            }
            menuAluno(teclado, usuario, academia);
        } else {
            System.out.println("Perfil invalido.");
        }
    }

    // Se a pessoa digitar letras em vez de numeros, retorna -1.
    public static int lerInteiro(Scanner teclado) {
        String texto = teclado.nextLine();
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException erro) {
            return -1;
        }
    }

    // Permite digitar dinheiro com virgula ou ponto.
    public static double lerValor(Scanner teclado) {
        String texto = teclado.nextLine();
        texto = texto.replace(',', '.');
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException erro) {
            return -1;
        }
    }

    public static void consultarDados(Usuario usuario) {
        System.out.println("ID: " + usuario.getID());
        System.out.println("Email: " + usuario.getEmail());
        System.out.println("Perfil: " + usuario.getPerfil());
    }

    // O administrador gerencia os cadastros da academia.
    private static void menuAdministrador(Scanner teclado, Usuario usuario, Academia academia) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== MENU ADMINISTRADOR ===");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Pesquisar aluno");
            System.out.println("4 - Alterar aluno");
            System.out.println("5 - Desativar aluno");
            System.out.println("6 - Gerenciar instrutores");
            System.out.println("7 - Gerenciar treinos");
            System.out.println("8 - Gerenciar pagamentos");
            System.out.println("9 - Gerenciar usuarios");
            System.out.println("10 - Consultar meus dados");
            System.out.println("0 - Logout");
            System.out.print("Escolha: ");
            opcao = lerInteiro(teclado);

            switch (opcao) {
                case 1:
                    cadastrarAluno(teclado, academia);
                    break;
                case 2:
                    academia.getAlunos().listar();
                    break;
                case 3:
                    System.out.print("Numero de cadastro do aluno: ");
                    int numero = lerInteiro(teclado);
                    academia.getAlunos().mostrarAluno(academia.getAlunos().pesquisar(numero));
                    break;
                case 4:
                    alterarAluno(teclado, academia);
                    break;
                case 5:
                    System.out.print("Numero de cadastro do aluno: ");
                    int desativar = lerInteiro(teclado);
                    if (academia.getAlunos().desativar(desativar)) {
                        System.out.println("Aluno desativado.");
                    } else {
                        System.out.println("Nao foi possivel desativar o aluno.");
                    }
                    break;
                case 6:
                    menuInstrutores(teclado, academia);
                    break;
                case 7:
                    menuTreinos(teclado, academia);
                    break;
                case 8:
                    menuPagamentos(teclado, academia);
                    break;
                case 9:
                    menuUsuarios(teclado, academia);
                    break;
                case 10:
                    consultarDados(usuario);
                    break;
                case 0:
                    System.out.println("Logout realizado.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        }
    }

    // Esta parte aproveita o cadastro de alunos desenvolvido originalmente.
    private static void cadastrarAluno(Scanner teclado, Academia academia) {
        System.out.print("Nome: ");
        String nome = teclado.nextLine();
        System.out.print("Idade: ");
        int idade = lerInteiro(teclado);
        System.out.print("Telefone: ");
        String telefone = teclado.nextLine();
        System.out.print("Email: ");
        String email = teclado.nextLine();
        System.out.print("CPF (11 digitos): ");
        String cpf = teclado.nextLine();

        if (academia.emailCompativelComPerfil(email, "ALUNO")
            && academia.getAlunos().cadastrar(nome, idade, telefone, email, cpf)) {
            System.out.println("Aluno cadastrado com sucesso!");
        } else {
            System.out.println("Cadastro nao realizado. Confira os dados, CPF e email (formato ou conflito).");
        }
    }

    private static void alterarAluno(Scanner teclado, Academia academia) {
        System.out.print("Numero de cadastro do aluno: ");
        int numero = lerInteiro(teclado);
        Aluno aluno = academia.getAlunos().pesquisar(numero);
        if (aluno == null || !aluno.getAtivo()) {
            System.out.println("Aluno nao encontrado ou inativo.");
            return;
        }

        academia.getAlunos().mostrarAluno(aluno);
        System.out.println("Digite os novos dados:");
        System.out.print("Nome: ");
        String nome = teclado.nextLine();
        System.out.print("Idade: ");
        int idade = lerInteiro(teclado);
        System.out.print("Telefone: ");
        String telefone = teclado.nextLine();
        System.out.print("Email: ");
        String email = teclado.nextLine();
        System.out.print("CPF (11 digitos): ");
        String cpf = teclado.nextLine();

        String emailAnterior = aluno.getEmail();
        if (!academia.emailDisponivelParaAlteracao(emailAnterior, email, "ALUNO")) {
            System.out.println("Email utilizado por outro login ou invalido.");
            return;
        }
        if (academia.getAlunos().alterar(numero, nome, idade, telefone, email, cpf)) {
            academia.atualizarEmailDoLogin(emailAnterior, email, "ALUNO");
            System.out.println("Dados alterados com sucesso!");
        } else {
            System.out.println("Alteracao nao realizada. Confira os dados e o CPF.");
        }
    }

    private static void menuInstrutores(Scanner teclado, Academia academia) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== INSTRUTORES ===");
            System.out.println("1 - Cadastrar instrutor");
            System.out.println("2 - Listar instrutores");
            System.out.println("3 - Pesquisar instrutor");
            System.out.println("4 - Alterar instrutor");
            System.out.println("5 - Desativar instrutor");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInteiro(teclado);

            switch (opcao) {
                case 1:
                    cadastrarInstrutor(teclado, academia);
                    break;
                case 2:
                    academia.getInstrutores().listar();
                    break;
                case 3:
                    System.out.print("Codigo do instrutor: ");
                    int codigo = lerInteiro(teclado);
                    Instrutor encontrado = academia.getInstrutores().pesquisar(codigo);
                    if (encontrado == null) {
                        System.out.println("Instrutor nao encontrado.");
                    } else {
                        System.out.println(encontrado);
                    }
                    break;
                case 4:
                    alterarInstrutor(teclado, academia);
                    break;
                case 5:
                    System.out.print("Codigo do instrutor: ");
                    int desativar = lerInteiro(teclado);
                    if (academia.getInstrutores().desativar(desativar)) {
                        System.out.println("Instrutor desativado.");
                    } else {
                        System.out.println("Nao foi possivel desativar.");
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        }
    }

    private static void cadastrarInstrutor(Scanner teclado, Academia academia) {
        System.out.print("Nome: ");
        String nome = teclado.nextLine();
        System.out.print("Especialidade: ");
        String especialidade = teclado.nextLine();
        System.out.print("Email: ");
        String email = teclado.nextLine();
        System.out.print("Telefone: ");
        String telefone = teclado.nextLine();
        if (academia.emailCompativelComPerfil(email, "INSTRUTOR")
            && academia.getInstrutores().cadastrar(nome, especialidade, email, telefone)) {
            System.out.println("Instrutor cadastrado.");
        } else {
            System.out.println("Nao foi possivel cadastrar. Confira os dados e o email.");
        }
    }

    private static void alterarInstrutor(Scanner teclado, Academia academia) {
        System.out.print("Codigo do instrutor: ");
        int codigo = lerInteiro(teclado);
        Instrutor instrutor = academia.getInstrutores().pesquisar(codigo);
        if (instrutor == null || !instrutor.getAtivo()) {
            System.out.println("Instrutor nao encontrado ou inativo.");
            return;
        }
        String emailAnterior = instrutor.getEmail();
        System.out.print("Nome: ");
        String nome = teclado.nextLine();
        System.out.print("Especialidade: ");
        String especialidade = teclado.nextLine();
        System.out.print("Email: ");
        String email = teclado.nextLine();
        System.out.print("Telefone: ");
        String telefone = teclado.nextLine();
        if (!academia.emailDisponivelParaAlteracao(emailAnterior, email, "INSTRUTOR")) {
            System.out.println("Email utilizado por outro login ou invalido.");
            return;
        }
        if (academia.getInstrutores().alterar(codigo, nome, especialidade, email, telefone)) {
            academia.atualizarEmailDoLogin(emailAnterior, email, "INSTRUTOR");
            System.out.println("Instrutor alterado.");
        } else {
            System.out.println("Nao foi possivel alterar.");
        }
    }

    private static void menuTreinos(Scanner teclado, Academia academia) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== TREINOS ===");
            System.out.println("1 - Atribuir treino");
            System.out.println("2 - Listar treinos");
            System.out.println("3 - Desativar treino");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInteiro(teclado);
            if (opcao == 1) {
                cadastrarTreino(teclado, academia, null);
            } else if (opcao == 2) {
                academia.getTreinos().listar();
            } else if (opcao == 3) {
                System.out.print("Codigo do treino: ");
                int codigo = lerInteiro(teclado);
                if (academia.getTreinos().desativar(codigo, null)) {
                    System.out.println("Treino desativado.");
                } else {
                    System.out.println("Treino nao encontrado ou ja desativado.");
                }
            } else if (opcao != 0) {
                System.out.println("Opcao invalida.");
            }
        }
    }

    // O administrador escolhe um instrutor. O instrutor logado usa seu proprio cadastro.
    private static void cadastrarTreino(Scanner teclado, Academia academia, Instrutor instrutorLogado) {
        academia.getAlunos().listarAtivosParaTreino();
        System.out.print("Numero de cadastro do aluno (0 para cancelar): ");
        int numeroAluno = lerInteiro(teclado);
        if (numeroAluno == 0) {
            return;
        }
        Aluno aluno = academia.getAlunos().pesquisar(numeroAluno);
        if (aluno == null || !aluno.getAtivo()) {
            System.out.println("Aluno ativo nao encontrado.");
            return;
        }

        int codigoInstrutor;
        if (instrutorLogado == null) {
            academia.getInstrutores().listar();
            System.out.print("Codigo do instrutor: ");
            codigoInstrutor = lerInteiro(teclado);
        } else {
            codigoInstrutor = instrutorLogado.getCodigo();
        }

        Instrutor instrutor = academia.getInstrutores().pesquisar(codigoInstrutor);
        if (instrutor == null || !instrutor.getAtivo()) {
            System.out.println("Instrutor ativo nao encontrado.");
            return;
        }
        System.out.print("Descricao do treino: ");
        String descricao = teclado.nextLine();
        if (!Academia.textoValido(descricao)) {
            System.out.println("Descricao invalida.");
            return;
        }
        // Cada treino tem sua propria lista de exercicios.
        ArrayList<String> exercicios = new ArrayList<String>();
        int opcao = 0;
        while (opcao != 2) {
            System.out.println("\n1 - Adicionar exercicio");
            System.out.println("2 - Concluir");
            System.out.println("0 - Cancelar treino");
            System.out.print("Escolha uma opcao: ");
            opcao = lerInteiro(teclado);

            if (opcao == 1) {
                System.out.print("Exercicio: ");
                String nome = teclado.nextLine();
                System.out.print("Series: ");
                int series = lerInteiro(teclado);
                System.out.print("Repeticoes: ");
                int repeticoes = lerInteiro(teclado);

                if (!Academia.textoValido(nome) || series < 1 || repeticoes < 1) {
                    System.out.println("Dados invalidos. Informe o nome e numeros maiores que zero.");
                } else {
                    // Guarda o nome, as series e as repeticoes em um unico texto.
                    String exercicio = nome + " | Series: " + series + " | Repeticoes: " + repeticoes;
                    exercicios.add(exercicio);
                    System.out.println("Exercicio adicionado!");
                }
            } else if (opcao == 0) {
                System.out.println("Treino cancelado.");
                return;
            } else if (opcao == 2) {
                if (exercicios.size() == 0) {
                    System.out.println("Adicione pelo menos um exercicio antes de concluir.");
                    opcao = 0;
                }
            } else {
                System.out.println("Opção invalida.");
            }
        }

        System.out.print("Dias por semana (1 a 7): ");
        int dias = lerInteiro(teclado);
        Treino treino = academia.getTreinos().cadastrar(numeroAluno, codigoInstrutor, descricao, exercicios, dias);
        if (treino == null) {
            System.out.println("Nao foi possivel cadastrar. Confira aluno, instrutor, descricao, exercicios e dias.");
        } else {
            System.out.println("Treino cadastrado! Codigo: " + treino.getCodigo());
        }
    }

    private static void menuPagamentos(Scanner teclado, Academia academia) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== PAGAMENTOS ===");
            System.out.println("1 - Registrar pagamento de aluno");
            System.out.println("2 - Listar todos os pagamentos");
            System.out.println("3 - Consultar pagamentos de aluno");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInteiro(teclado);
            if (opcao == 1) {
                System.out.print("Numero de cadastro do aluno: ");
                int numero = lerInteiro(teclado);
                System.out.print("Valor do pagamento: R$ ");
                double valor = lerValor(teclado);
                System.out.println("Forma: 1 - Pix | 2 - Cartao | 3 - Boleto");
                System.out.print("Escolha: ");
                int forma = lerInteiro(teclado);
                if (academia.getPagamentos().registrar(numero, forma, valor)) {
                    System.out.println("Pagamento registrado.");
                } else {
                    System.out.println("Nao foi possivel registrar. Confira aluno ativo, valor e forma.");
                }
            } else if (opcao == 2) {
                academia.getPagamentos().listar();
            } else if (opcao == 3) {
                System.out.print("Numero de cadastro do aluno: ");
                int numero = lerInteiro(teclado);
                Aluno aluno = academia.getAlunos().pesquisar(numero);
                if (aluno == null) {
                    System.out.println("Aluno nao encontrado.");
                } else {
                    academia.getPagamentos().listarDoAluno(aluno);
                }
            } else if (opcao != 0) {
                System.out.println("Opcao invalida.");
            }
        }
    }

    private static void menuUsuarios(Scanner teclado, Academia academia) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== USUARIOS ===");
            System.out.println("1 - Cadastrar usuario");
            System.out.println("2 - Listar usuarios");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = lerInteiro(teclado);
            if (opcao == 1) {
                System.out.print("Email: ");
                String email = teclado.nextLine();
                System.out.print("Senha: ");
                String senha = teclado.nextLine();
                System.out.println("Perfil: 1 - Administrador | 2 - Instrutor | 3 - Aluno");
                System.out.print("Escolha: ");
                int escolha = lerInteiro(teclado);
                String perfil = "INVALIDO";
                if (escolha == 1) {
                    perfil = "ADMINISTRADOR";
                } else if (escolha == 2) {
                    perfil = "INSTRUTOR";
                } else if (escolha == 3) {
                    perfil = "ALUNO";
                }
                if (academia.cadastrarUsuario(email, senha, perfil)) {
                    System.out.println("Usuario cadastrado. Use o mesmo email no cadastro de aluno/instrutor.");
                } else {
                    System.out.println("Nao foi possivel cadastrar usuario.");
                }
            } else if (opcao == 2) {
                for (int i = 0; i < academia.getUsuarios().size(); i++) {
                    Usuario usuario = academia.getUsuarios().get(i);
                    System.out.println("Usuario #" + usuario.getID() + " | " + usuario.getEmail()
                        + " | " + usuario.getPerfil());
                }
            } else if (opcao != 0) {
                System.out.println("Opção invalida.");
            }
        }
    }

    // O instrutor consulta alunos e gerencia apenas seus proprios treinos.
    private static void menuInstrutor(Scanner teclado, Usuario usuario, Academia academia) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== MENU INSTRUTOR ===");
            System.out.println("1 - Consultar meus dados");
            System.out.println("2 - Consultar um aluno");
            System.out.println("3 - Atribuir treino a aluno");
            System.out.println("4 - Listar meus treinos");
            System.out.println("5 - Desativar um dos meus treinos");
            System.out.println("0 - Logout");
            System.out.print("Escolha: ");
            opcao = lerInteiro(teclado);

            // Busca o instrutor pelo e-mail usado no login.
            Instrutor instrutor = academia.getInstrutores().pesquisarPorEmail(usuario.getEmail());
            switch (opcao) {
                case 1:
                    consultarDados(usuario);
                    if (instrutor != null) {
                        System.out.println(instrutor);
                    }
                    break;
                case 2:
                    System.out.print("Numero de cadastro do aluno: ");
                    int numero = lerInteiro(teclado);
                    Aluno aluno = academia.getAlunos().pesquisar(numero);
                    if (aluno == null || !aluno.getAtivo()) {
                        System.out.println("Aluno ativo nao encontrado.");
                    } else {
                        // Nao mostra o CPF para o instrutor.
                        System.out.println("Aluno #" + aluno.getMatricula() + " | " + aluno.getNome()
                            + " | Email: " + aluno.getEmail());
                    }
                    break;
                case 3:
                    if (instrutor == null || !instrutor.getAtivo()) {
                        System.out.println("Seu login precisa de um cadastro de instrutor ativo.");
                    } else {
                        cadastrarTreino(teclado, academia, instrutor);
                    }
                    break;
                case 4:
                    if (instrutor == null) {
                        System.out.println("Cadastro de instrutor nao encontrado.");
                    } else {
                        academia.getTreinos().listarDoInstrutor(instrutor);
                    }
                    break;
                case 5:
                    if (instrutor == null || !instrutor.getAtivo()) {
                        System.out.println("Cadastro de instrutor nao encontrado ou inativo.");
                    } else {
                        System.out.print("Codigo do treino: ");
                        int codigo = lerInteiro(teclado);
                        if (academia.getTreinos().desativar(codigo, instrutor)) {
                            System.out.println("Treino desativado.");
                        } else {
                            System.out.println("Treino nao encontrado ou de outro instrutor.");
                        }
                    }
                    break;
                case 0:
                    System.out.println("Logout realizado.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        }
    }

    // O aluno so consulta os dados ligados ao email do proprio login.
    private static void menuAluno(Scanner teclado, Usuario usuario, Academia academia) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== MENU ALUNO ===");
            System.out.println("1 - Consultar meus dados de login");
            System.out.println("2 - Consultar meu cadastro de aluno");
            System.out.println("3 - Consultar meus pagamentos");
            System.out.println("4 - Consultar meus treinos");
            System.out.println("0 - Logout");
            System.out.print("Escolha: ");
            opcao = lerInteiro(teclado);

            if (opcao == 0) {
                System.out.println("Logout realizado.");
            } else if (opcao == 1) {
                consultarDados(usuario);
            } else if (opcao >= 2 && opcao <= 4) {
                Aluno aluno = academia.getAlunos().pesquisarPorEmail(usuario.getEmail());
                if (aluno == null || !aluno.getAtivo()) {
                    System.out.println("Não existe cadastro ativo com o email deste login.");
                } else if (opcao == 2) {
                    academia.getAlunos().mostrarAluno(aluno);
                } else if (opcao == 3) {
                    academia.getPagamentos().listarDoAluno(aluno);
                } else {
                    academia.getTreinos().listarDoAluno(aluno);
                }
            } else {
                System.out.println("Opção inválida.");
            }
        }
    }
}
