public abstract class User {
    private int userID;
    private String name;
    private String email;
    private String role;
    private String password;

    public User(int userID, String name, String email, String role, String password) {
        this.userID = userID;
        this.name = name;
        this.email = email;
        this.role = role;
        this.password = password;
    }
    public abstract void displayRole();
    public abstract void login();

    public void logout(PrintDivider print) {
        System.out.println("User " + name + " UserID " + userID + " logged out successfully.");
        print.displayLine();
    }
    public void viewProfile(PrintDivider print) {
        print.displayLine();
        System.out.println("*** My Profile ***");
        System.out.println("User ID: " + userID);
        System.out.println("Name   : " + name);
        System.out.println("Email  : " + email);
        System.out.println("Role   : " + role);
    }


    public int getUserID()       { return userID; }
    public String getName()      { return name; }
    public String getEmail()     { return email; }
    public String getRole()      { return role; }
    public String getPassword()  { return password; }

    public void setUserID(int userID)       { this.userID = userID; }
    public void setName(String name)        { this.name = name; }
    public void setEmail(String email)      { this.email = email; }
    public void setRole(String role)        { this.role = role; }
    public void setPassword(String password){ this.password = password; }
}
