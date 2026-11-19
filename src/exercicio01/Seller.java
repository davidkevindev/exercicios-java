package exercicio01;

public non-sealed class Seller extends Employee {
    private int salesCount;

    public Seller(){}

    public Seller(String name, String email, String password, boolean admin){
        this.name = name;
        this.email = email;
        this.password = password;
        this.admin = admin;
    }

    public int getSalesCount(){
        return salesCount;
    }

    public void setSalesCount(int salesCount){
        this.salesCount = salesCount;
    }

    public void newSale() {
        if (!admin) {
            setSalesCount(getSalesCount() + 1);
            System.out.println("Sale completed successful!");
        }else{
            System.out.println("User does not have permission to perform this operation");
        }
    }
}
