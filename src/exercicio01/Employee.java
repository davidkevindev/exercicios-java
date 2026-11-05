package exercicio01;

public sealed class Employee permits Manager, Seller, Attendant {
    protected String name;
    protected String mail;
    protected String password;
    protected boolean admin;
    protected boolean userOn;

    public String getName(){return name;}

    public void setName(String name){this.name = name;}

    public String getMail(){return mail;}

    public void setMail(String mail){this.mail = mail;}

    public String getPassword(){return password;}

    public void setPassword(String password){this.password = password;}

    public boolean getAdmin(){return admin;}

    public void login(){
        System.out.println("Login successful!");
    }

    public void logout(){
        System.out.println("Logout successful!");
    }

    public void updateProfile(){

    }

}
