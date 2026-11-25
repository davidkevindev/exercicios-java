package exercicio01;

public abstract sealed class Employee permits Manager, Seller, Attendant {
    protected String name;
    protected String email;
    protected String password;
    protected boolean admin;
    protected boolean userOn;

    public String getName(){return name;}

    public void setName(String name){this.name = name;}

    public String getEmail(){return email;}

    public void setEmail(String email){this.email = email;}

    public String getPassword(){return password;}

    public void setPassword(String password){this.password = password;}

    public boolean getAdmin(){return admin;}

    public void setUserOn(boolean userOn){this.userOn = userOn;}

    public boolean getUserOn(){return userOn;}

    public void login(String name, String password) {
        if(name.equals(this.name) && password.equals(this.password)){
            System.out.println("Login successful!");
            setUserOn(true);

        }else{
            System.out.println("Error, please try again");

        }
    }

    public void logout() {
        if (getUserOn()) {
            System.out.println("Logout successful");
            setUserOn(false);

        }else{
            System.out.println("User is not logged");

        }
    }

    public void updateProfile(String name, String email, String password) {

        if (!name.equals(this.name) || !password.equals(this.password) || !email.equals(this.email)) {
                if (getUserOn()) {
                    System.out.println("User information updated successfully!");
                    setName(name);
                    setEmail(email);
                    setPassword(password);

                }else {
                    System.out.println("User login required");

                }
            } else {
                System.out.println("No changes were made");

            }
        }

    public void updatePassword(String password){

        if(!password.equals(this.password)) {
            System.out.println("Password updated successful!");
            setPassword(password);

        }else{
            System.out.println("No changes were made");

        }
    }

    protected int cashBalance;
    protected int salesCount;

    public int getCashBalance() {
        return cashBalance;
    }

    public void setCashBalance(int cashBalance) {
        this.cashBalance = cashBalance;
    }

    public int getSalesCount() {
        return salesCount;
    }

    public void setSalesCount(int salesCount) {
        this.salesCount = salesCount;
    }

    public void generateFinancialReport(int salesCount, int cashBalance){
        System.out.println("User does not have permission to perform this operation");
    }

    public void consultSales(int salesCount) {
        System.out.println("Sales: " + salesCount);
    }

    public void newSale() {
        System.out.println("User does not have permission to perform this operation");
    }

    public void receivedPayment(int valuePayment) {
        System.out.println("User does not have permission to perform this operation");
    }

}
