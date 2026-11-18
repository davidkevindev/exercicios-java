package exercicio01;

public non-sealed class Seller extends Employee {

    private int salesCount;

    public Seller(String name, String email, String password){
        this.name = name;
        this.email = email;
        this.password = password;
        admin = false;
    }

    public int getSalesCount(){
        return salesCount;
    }

    public void setSalesCount(int salesCount){
        this.salesCount = salesCount;
    }

    public void newSale(){
        setSalesCount(getSalesCount()+1);
        System.out.println("Sale completed successful!");
    }
}
