package exercicio01;

public sealed class Funcionario permits Gerente, Vendedor, Atendente {
    protected String nome;
    protected String email;
    protected String senha;
    protected boolean administrador;
}
