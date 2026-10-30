package exercicio01;

public non-sealed class Atendente extends Funcionario {

    private int valorCaixa;

    public Atendente(String nome, String email, String senha){
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        administrador = false;
    }

    public int getValorCaixa(){return valorCaixa;}

    public void setValorCaixa(int valorCaixa){this.valorCaixa = valorCaixa;}

}
