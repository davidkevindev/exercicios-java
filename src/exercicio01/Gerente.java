package exercicio01;

public non-sealed class Gerente extends Funcionario{
    public Gerente(String nome, String email, String senha){
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        administrador = true;
    }
}
