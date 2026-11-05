package exercicio01;

public non-sealed class Attendant extends Employee {

    private int cashBalance;

    public Attendant(String name, String mail, String password){
        this.name = name;
        this.mail = mail;
        this.password = password;
        admin = false;
    }

    public int getCashBalance(){return cashBalance;}

    public void setCashBalance(int cashBalance){this.cashBalance = cashBalance;}

}
