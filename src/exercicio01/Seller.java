package exercicio01;

public non-sealed class Seller extends Employee {

    private int salesCount;

    public Seller(String name, String mail, String password){
        this.name = name;
        this.mail = mail;
        this.password = password;
        admin = false;
    }

    public int getSalesCount(){return salesCount;}

    public void setSalesCount(int salesCount){this.salesCount = salesCount;}

}
