package exercicio01;

public non-sealed class Vendedor extends Funcionario {

    private int quantidadeVendas;

    public Vendedor(String nome, String email, String senha){
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        administrador = false;
    }
}
