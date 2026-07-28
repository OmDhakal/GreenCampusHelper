import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static ArrayList<NormalUser> students = new ArrayList<>();
    static ArrayList<Admin>     admins   = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PrintDivider print = new PrintDivider();
        System.out.println("***Green Campus Helper***");
        print.displayLine();
        while (true) {
            try {
                System.out.println("1. Registration");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("What would you like to do: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 1) {
                    registration(scanner, print);
                } else if (choice == 2) {
                    login(scanner, print);
                } else if (choice == 3) {
                    System.out.println("Thank you for using Green Campus Helper. Goodbye!");
                    break;
                } else {
                    System.out.println("Invalid input. Please enter 1, 2, or 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please type a number!");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
   public static void registration(Scanner scanner,PrintDivider print) {
        print.displayLine();
        System.out.println("***User Registration***");
        int userID;
        while (true) {
            try {
                System.out.print("Please enter your User ID (numbers only): ");
                userID = Integer.parseInt(scanner.nextLine().trim());
                if (isDuplicateID(userID)) {
                    System.out.println("That User ID is already taken. Please choose another.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("User ID must contain numbers only.");
            }
        }
        String name;
        while (true) {
            System.out.print("Please enter your full name: ");
            name = scanner.nextLine();
            boolean valid = true;
            for(int i = 0; i < name.length(); i++){
                char ch = name.charAt(i);
                if(!(Character.isLetter(ch) || ch == ' ')){
                    valid = false;
                    break;
                }
            }
            String[] parts = name.split(" ");
            for (String part : parts) {
                if (part.isEmpty() || !Character.isUpperCase(part.charAt(0))) {
                    valid = false;
                    break;
                }
            }

            if (valid && name.length() >= 5) {
                break;
            } else {
                System.out.println("Invalid name! Please enter full name with capital first and last name");
            }

        }
        String email;
        while (true) {
            System.out.print("Please enter your email: ");
            email = scanner.nextLine().trim();
            if (email.contains("@") && email.contains(".com")) {
                break;
            } else {
                System.out.println("Please enter a valid email (must contain '@' and '.com').");
            }
        }
        String password;
        while (true) {
            while (true) {
                System.out.print("Please enter your password: ");
                password = scanner.nextLine();
                if (!password.isEmpty()
                        && Character.isLetter(password.charAt(0))
                        && (password.contains("@") || password.contains("&"))
                        && Character.isDigit(password.charAt(password.length() - 1))) {
                    break;
                } else {
                    System.out.println("Password must: start with a letter, "
                            + "contain '@' or '&', and end with a digit.");
                }
            }
            System.out.print("Confirm your password: ");
            String confirm = scanner.nextLine();
            if (confirm.equals(password)) {
                break;
            } else {
                System.out.println("Passwords do not match. Please try again.");
            }
        }
        while (true) {
            System.out.print("Enter your role (Admin / Student): ");
            String role = scanner.nextLine().trim();

            if (role.equalsIgnoreCase("admin")) {
                Admin admin = new Admin(userID, name, email, "Admin", password, students);
                admins.add(admin);
                User user = admin;
                user.login();
                user.displayRole();
                System.out.println("Admin registered successfully!");
                break;

            } else if (role.equalsIgnoreCase("student")) {
                NormalUser student = new NormalUser(userID, name, email, "Student", password);
                students.add(student);
                User user = student;
                user.login();
                user.displayRole();
                System.out.println("Student registered successfully!");
                break;
            } else {
                System.out.println("Invalid role. Please enter 'Admin' or 'Student'.");
            }
        }
        print.displayLine();
    }

    public static void login(Scanner scanner, PrintDivider print) {
        print.displayLine();
        System.out.println("***  Login ***");
        int userID;
        while (true) {
            try {
                System.out.print("Please enter your User ID: ");
                userID = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("User ID must contain numbers only.");
            }
        }
        String password;
        while (true) {
            System.out.print("Please enter your password: ");
            password = scanner.nextLine();
            if (!password.isEmpty()
                    && Character.isLetter(password.charAt(0))
                    && (password.contains("@") || password.contains("&"))
                    && Character.isDigit(password.charAt(password.length() - 1))) {
                break;
            } else {
                System.out.println("Password must: start with a letter, "
                        + "contain '@' or '&', and end with a digit.");
            }
        }

        for (Admin admin : admins) {
            if (userID == admin.getUserID() && password.equals(admin.getPassword())) {
                admin.login();
                admin.displayRole();
                adminMenu(scanner, admin, print);
                return;
            }
        }
        for (NormalUser student : students) {
            if (userID == student.getUserID() && password.equals(student.getPassword())) {
                student.login();
                student.displayRole();
                userMenu(scanner, student, print);
                return;
            }
        }
        System.out.println("No user found. Please try again.");
        print.displayLine();
    }

    public static void userMenu(Scanner scanner, NormalUser student,PrintDivider print) {
        while (true) {
            print.displayLine();
            System.out.println("*** User Menu ***");
            System.out.println("1.Log Activity");
            System.out.println("2.View My Activities");
            System.out.println("3.View Profile");
            System.out.println("4.Delete an Activity");
            System.out.println("5.Logout");
            System.out.print("What would you like to do: ");
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                if (choice == 1) {
                    student.logActivity(scanner, print);
                } else if (choice == 2) {
                    student.viewMyActivities(print);
                } else if (choice == 3) {
                    student.viewProfile(print);
                } else if (choice == 4) {
                    student.deleteActivity(scanner, print);
                } else if (choice == 5) {
                    student.logout(print);
                    return;
                } else {
                    System.out.println("Invalid input!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please type a number!");
                scanner.nextLine();
            }
        }
    }
    public static void adminMenu(Scanner scanner, Admin admin, PrintDivider print) {
        while (true) {
            print.displayLine();
            System.out.println("*** Admin Menu ***");
            System.out.println("1.View all logged activities");
            System.out.println("2.Generate report");
            System.out.println("3.View Your Profile");
            System.out.println("4.Logout");
            System.out.print("What would you like to do: ");
            try {
                int option = scanner.nextInt();
                scanner.nextLine();
                if (option == 1) {
                    admin.viewAllActivities(print);
                } else if (option == 2) {
                    admin.generateReport(print);
                } else if (option == 3) {
                    admin.viewProfile(print);
                } else if (option == 4) {
                    admin.logout(print);
                    return;
                } else {
                    System.out.println("Invalid input!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please type a number!");
                scanner.nextLine();
            }
        }
    }
    private static boolean isDuplicateID(int id) {
        for (Admin admin : admins) {
            if (admin.getUserID() == id) {
                return true;
            }
        }
        for (NormalUser student : students) {
            if (student.getUserID() == id) {
                return true;
            }
        }
        return false;
    }
}
