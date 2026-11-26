//CLASSE QUE REPRESENTA UM USUÁRIO NA ACADEMIA
public class Usuario {

    //ATRIBUTOS DESSA CLASSE (O QUE TODOS TEM QUE TER?)
    private int ID;
    private String email;
    private String senha;
    private String perfil;

    //CONSTRUTOR DA CLASSE
    //(INSTANCIANDO O OBJETO NA MEMÓRIA E INICIALIZANDO OS ATRIBUTOS)
    public Usuario(int ID, String email, String senha, String perfil) {
        this.ID= ID;
        this.email= email;         //O PRIVATE IMPEDE QUE OUTRAS PARTES DO
        this.senha = senha;        //PROGRAMA MODIFIQUEM ESSES ATRIBUTOS DIRETAMENTE
        this.perfil = perfil;
    }

    //MÉTODOS (GETTERS)
    public int getID() {
        return ID;
    }

    public String getEmail() {
        return email;
    }

    // Mantem o email do login atualizado quando o administrador altera o cadastro.
    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public String getPerfil() {
        return perfil;
    }

    

}
