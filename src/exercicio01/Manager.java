package exercicio01;

public non-sealed class Manager extends Employee{

    public Manager(String name, String mail, String password){
        this.name = name;
        this.mail = mail;
        this.password = password;
        admin = true;
    }

    public void generateFinancialReport(int salesCount, int cashBalance){
        System.out.printf("%d sales were made %n", salesCount);
        System.out.printf("Current cash balance: R$%d", cashBalance);
    }

    public void consultSales(int salesCount){

    }

}
