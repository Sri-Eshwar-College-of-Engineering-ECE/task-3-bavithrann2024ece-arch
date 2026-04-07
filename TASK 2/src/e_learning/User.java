package e_learning;

public class User {
	private int userID;
    private String userName;
    private String userRole;

    public User(int userID, String userName, String userRole) {
        this.userID = userID;
        this.userName = userName;
        this.userRole = userRole;
    }

    public String getRole() {
        return userRole;
    }

    public void displayDetails() {
        System.out.println("\nUser ID: " + userID);
        System.out.println("Name: " + userName);
        System.out.println("Role: " + userRole);
    }
}
