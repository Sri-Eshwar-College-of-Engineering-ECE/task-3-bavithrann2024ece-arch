package e_learning;

import java.util.Scanner;

public class ELearningDashboard {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Role (Student/Instructor/Admin): ");
        String role = sc.nextLine();

        User user = new User(id, name, role);

        DashboardService service = new DashboardService();
        service.showDashboard(user);

        sc.close();
    }
}
