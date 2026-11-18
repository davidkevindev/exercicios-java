package exercicio01;

public sealed class Employee permits Manager, Seller, Attendant {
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
            this.userOn = true;
        }else{
            System.out.println("Error: " + this.name + " " + this.password);
        }
    }

    public void logout(){
        System.out.println("Logout successful");
        this.userOn = false;
        System.exit(0);
    }

    public void updateProfile(String name, String email, String password, boolean userOn) {

        if (!name.equals(this.name) || !password.equals(this.password) || !email.equals(this.email)) {
                if (this.userOn) {
                    System.out.println("User information updated successfully!");
                    this.name = name;
                    this.email = email;
                    this.password = password;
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
        }else{
            System.out.println("No changes were made");
        }
    }

}
