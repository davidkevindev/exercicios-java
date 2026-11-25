package exercicio01;

public non-sealed class Seller extends Employee {
    protected int salesCount;

    public Seller(String name, String email, String password){
        this.name = name;
        this.email = email;
        this.password = password;
        this.admin = false;
    }

    @Override
    public void newSale() {
        setSalesCount(getSalesCount() + 1);
        System.out.println("Sale completed successful!");
    }
}
