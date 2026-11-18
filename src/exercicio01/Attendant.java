package exercicio01;

public non-sealed class Attendant extends Employee {

    private int cashBalance;

    public Attendant(String name, String email, String password){
        this.name = name;
        this.email = email;
        this.password = password;
        admin = false;
    }

    public int getCashBalance(){
        return cashBalance;
    }

    public void setCashBalance(int cashBalance){
        this.cashBalance = cashBalance;
    }

    public void receivedPayment(int valuePayment){
        setCashBalance(getCashBalance() + valuePayment);
        System.out.println("Received payment successful!");
    }

}
