import java.util.ArrayList;

public class Login {

    //MÉTODO PARA EFETUAR O LOGIN
    public static Usuario login(ArrayList<Usuario> usuarios, String emailRecebido, String senhaRecebida) {

        //PERCORRENDO A LISTA DE USUÁRIOS
        for (int i = 0; i < usuarios.size(); i++) {
           
            //VARIÁVEL DO TIPO USUÁRIO P/OBTER UM USUÁRIO DA LISTA
            Usuario conta = usuarios.get(i);

            //CONDIÇÃO DE SUCESSO POR VERIFICAÇÃO
            if (conta.getEmail().equalsIgnoreCase(emailRecebido) && conta.getSenha().equals(senhaRecebida)) {

                return conta;
            }

        }

        //CASO O SISTEMA NÃO ENCONTRE UM USUÁRIO CORRESPONDENTE AO LOGIN
        return null;
    }


}
