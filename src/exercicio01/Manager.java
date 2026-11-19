package exercicio01;

public non-sealed class Manager extends Employee {
    public Manager(){}

    public Manager(String name, String email, String password, boolean admin) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.admin = admin;
    }

    public void generateFinancialReport(int salesCount, int cashBalance, boolean admin) {
        if(admin){
            System.out.printf("%d sales were made %n", salesCount);
            System.out.printf("Current cash balance: R$%d\n", cashBalance);
        }else{
            System.out.println("Access denied");
        }
    }

    public void consultSales(int salesCount, boolean admin) {
        if (admin) {
            System.out.println("Sales: " + salesCount);
        }else{
            System.out.println("User does not have permission to perform this operation");
        }
    }
}
