package exercicio01;
//Implementado StoreBalance para não atribuir valores de loja ao Employee

public class StoreBalance {
    private int salesCount;
    private int cashBalance;

    public int getSalesCount() {
        return salesCount;
    }

    public void setSalesCount(int salesCount) {
        this.salesCount = salesCount;
    }

    public int getCashBalance() {
        return cashBalance;
    }

    public void setCashBalance(int cashBalance) {
        this.cashBalance = cashBalance;
    }
}
