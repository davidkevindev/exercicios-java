package exercicio01;

public non-sealed class Attendant extends Employee {

    public Attendant(String name, String email, String password){
        this.name = name;
        this.email = email;
        this.password = password;
        this.admin = false;
    }

    @Override
    public void receivedPayment(int valuePayment) {
        setCashBalance(getCashBalance() + valuePayment);
        System.out.println("Received payment successful!");
    }

}
