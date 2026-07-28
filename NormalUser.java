import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class NormalUser extends User {
    private ArrayList<GreenActivity> activities = new ArrayList<>();

    public NormalUser(int userID, String name, String email, String role, String password) {
        super(userID, name, email, role, password);
    }

    @Override
    public void displayRole() {
        System.out.println("You are logged in as: Student");
    }

    @Override
    public void login() {
        System.out.println("Student " + getName() + " logged in successfully.");
    }

    public void logActivity(Scanner scanner, PrintDivider print) {
        print.displayLine();
        System.out.println("*********** Log Green Activity **************");
        System.out.println("1.Walking or cycling instead of using vehicles (3 pts)");
        System.out.println("2.Saving electricity                           (4 pts)");
        System.out.println("3.Using reusable materials                     (5 pts)");
        System.out.print("What would you like to log: ");
        try {
            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice < 1 || choice > 3) {
                System.out.println("Invalid choice!!");
                return;
            }
            GreenActivity activity = new GreenActivity(choice);
            activities.add(activity);
            System.out.println("Activity logged successfully!");
            System.out.println("Activity ID: " + activity.getActivityID());
            System.out.println("Date       : " + activity.getDate());
            System.out.println("Points:    : " + activity.getPoints());
        } catch (InputMismatchException e) {
            System.out.println("Invalid input Please enter a number");
            scanner.nextLine();
        }
    }
    public void viewMyActivities(PrintDivider print) {
        print.displayLine();
        System.out.println("********** " + getName() + " Activities********");
        if (activities.isEmpty()) {
            System.out.println("No activities logged yet");
            return;
        }
        int totalPoints = 0;
        for (GreenActivity activity : activities) {
            System.out.println(activity);
            totalPoints += activity.getPoints();
        }
        System.out.println("Total activities: " + activities.size());
        System.out.println("Total points    : " + totalPoints);
    }
    public ArrayList<GreenActivity> getActivities() {
        return activities;
    }
    public int getTotalPoints() {
        int total = 0;
        for (GreenActivity a : activities) total += a.getPoints();
        return total;
    }
    public void deleteActivity(Scanner scanner, PrintDivider print) {
        print.displayLine();
        System.out.println("*** Delete an Activity ***");
        if (activities.isEmpty()) {
            System.out.println("You have no activities to delete.");
            return;
        }
        viewMyActivities(print);
        System.out.print("Enter the ActivityID to delete: ");
        try {
            int id = scanner.nextInt();
            GreenActivity delete = null;
            for (GreenActivity a : activities) {
                if (a.getActivityID() == id) {
                    delete = a;
                    break;
                }
            }
            if (delete != null) {
                activities.remove(delete);
                System.out.println("Activity ID " + id + " deleted successfully.");
            } else {
                System.out.println("No activity found with ID " + id + ".");
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid numeric Activity ID.");
            scanner.nextLine();
        }
    }

}
