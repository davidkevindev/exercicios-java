package exercicio01;

public sealed class Funcionario permits Gerente, Vendedor, Atendente {
    protected String nome;
    protected String email;
    protected String senha;
    protected boolean administrador;
    protected boolean usuarioLogado;

    public String getNome(){return nome;}

    public void setNome(String nome){this.nome = nome;}

    public String getEmail(){return email;}

    public void setEmail(String email){this.email = email;}

    public void setSenha(String senha){this.senha = senha;}

    public boolean getAdmin(){return administrador;}

    public void realizarLogin(){
        System.out.println("Realize o login com seu e-mail e senha");
    }

    public void realizarLogoff(){
        System.out.println("Usuário realizou logoff!");
    }

    public void alterarDados(){

    }

}
