package exercicio01;

public non-sealed class Attendant extends Employee {
    private int cashBalance;

    public Attendant(){}

    public Attendant(String name, String email, String password, boolean admin){
        this.name = name;
        this.email = email;
        this.password = password;
        this.admin = admin;
    }

    public int getCashBalance(){
        return cashBalance;
    }

    public void setCashBalance(int cashBalance){
        this.cashBalance = cashBalance;
    }

    public void receivedPayment(int valuePayment) {
        if (!admin) {
            setCashBalance(getCashBalance() + valuePayment);
            System.out.println("Received payment successful!");
        }else{
            System.out.println("User does not have permission to perform this operation");
        }
    }
}
