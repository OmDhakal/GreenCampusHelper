import java.util.ArrayList;

public class Admin extends User implements Reportable {
    private ArrayList<NormalUser> students;

    public Admin(int userID, String name, String email, String role,
                 String password, ArrayList<NormalUser> students) {
        super(userID, name, email, role, password);
        this.students = students;
    }

    @Override
    public void displayRole() {
        System.out.println("You are logged in as: Admin");
    }

    @Override
    public void login() {
        System.out.println("Admin " + getName() + " logged in successfully.");
    }

    public void viewAllActivities(PrintDivider print) {
        print.displayLine();
        System.out.println("*****All Logged Activities******");
        boolean anyFound = false;
        for (NormalUser student : students) {
            if (!student.getActivities().isEmpty()) {
                anyFound = true;
                System.out.println("Student: " + student.getName()
                        + " UserID: " + student.getUserID());
                for (GreenActivity activity : student.getActivities()) {
                    System.out.println(activity);
                }
            }
        }
        if (!anyFound) {
            System.out.println("No activities have been logged by any student yet.");
        }
    }

    @Override
    public void generateReport(PrintDivider print) {
        print.displayLine();
        System.out.println("******GREEN CAMPUS REPORT*******");

        int totalActivities = 0;
        int totalPoints = 0;
        int walking = 0;
        int electricity = 0;
        int reusable = 0;

        for (NormalUser student : students) {
            totalActivities += student.getActivities().size();
            totalPoints += student.getTotalPoints();
            for (GreenActivity activity : student.getActivities()) {
                if (activity.getActivityType() == 1) {
                    walking++;
                } else if (activity.getActivityType() == 2) {
                    electricity++;
                } else if (activity.getActivityType() == 3) {
                    reusable++;
                }
            }
        }

            System.out.println("Total students registered : " + students.size());
            System.out.println("Total activities logged   : " + totalActivities);
            System.out.println("Total green points earned : " + totalPoints);

            String mostPopular = "Walking/cycling";
            int max = walking;

            if(electricity > max){
                max = electricity;
                mostPopular = "Saving Electricity";
            }
            if(reusable > max){
                max = reusable;
                mostPopular = "Reusable Materials";
            }
            if(max > 0){
                System.out.println();
                System.out.println("Most popular activity: "  +
                        mostPopular + " -" + max + " times");
            }
        }
    }

