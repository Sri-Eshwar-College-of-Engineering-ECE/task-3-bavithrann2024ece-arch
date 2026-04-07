package e_learning;

public class DashboardService {

    public void showDashboard(User user) {

        user.displayDetails();

        System.out.println("\n--- Dashboard ---");

        if (user.getRole().equalsIgnoreCase("Student")) {
            System.out.println("Access: View Courses, Submit Assignments");
        } 
        else if (user.getRole().equalsIgnoreCase("Instructor")) {
            System.out.println("Access: Upload Courses, Grade Students");
        } 
        else if (user.getRole().equalsIgnoreCase("Admin")) {
            System.out.println("Access: Manage Users, System Settings");
        } 
        else {
            System.out.println("Invalid Role!");
        }
    }
}
