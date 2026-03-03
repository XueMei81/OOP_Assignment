import java.util.ArrayList;
import java.util.Scanner;

public class MainMenu {

    private static ArrayList<User> users = new ArrayList<>();
    private static CommunityForum forum = new CommunityForum();
    private static FAQMenu faqMenu = new FAQMenu(); 
    private static MissionMenu missionMenu = new MissionMenu();
    private static CourseMenu courseMenu = new CourseMenu();
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean quit = false;
        User currentUser = null;

        while (!quit) {
            System.out.println("*****************************************************************");
            System.out.println("*             \\(^o^)/* WELCOME TO SYSTEM! *\\(^o^)/            *");
            System.out.println("*****************************************************************");
            System.out.println("Enter 1 to Sign up.");
            System.out.println("Enter 2 to Login.");
            System.out.println("Enter 3 to quit.");
            System.out.println("-----------------------------------------------------------------");
            System.out.print("Please enter: ");
            String selection = scanner.nextLine();

            switch (selection) {
                case "1":
                    System.out.println("Sign up page");
                    currentUser = signUp(scanner);
                    if (currentUser != null) {
                        users.add(currentUser);
                        forum.addUser(currentUser);
                        faqMenu.addUser(currentUser); 
                        missionMenu.addUser(currentUser);
                        courseMenu.addUser(currentUser);
                        donation.addUser(currentUser);
                        System.out.println("Registration successful. Welcome, " + currentUser.getFName() + "!");
                        menuAfterLogin(scanner, currentUser);
                    }
                    break;
                case "2":
                    System.out.println("Login page");
                    currentUser = login(scanner);
                    if (currentUser != null) {
                        menuAfterLogin(scanner, currentUser);
                    }
                    break;
                case "3":
                    quit = true;
                    System.out.println("Exiting the system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid selection. Please try again.");
                    break;
            }
        }

        scanner.close();
    }

    private static User signUp(Scanner scanner) {
        System.out.println("*****************************************************************");
        System.out.println("*               Welcome to the registration page                *");
        System.out.println("*****************************************************************");

        String fName;
        while (true) {
            System.out.print("First Name: ");
            fName = scanner.nextLine();
            if (fName.matches("[a-zA-Z]+")) {
                break;
            } else {
                System.out.println("First Name can only contain alphabet characters. Please try again.");
            }
        }

        String lName;
        while (true) {
            System.out.print("Last Name: ");
            lName = scanner.nextLine();
            if (lName.matches("[a-zA-Z]+")) {
                break;
            } else {
                System.out.println("Last Name can only contain alphabet characters. Please try again.");
            }
        }

        String email;
        while (true) {
            System.out.print("Email: ");
            email = scanner.nextLine();
            if (email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
                break;
            } else {
                System.out.println("Invalid email format. Please try again.");
            }
        }

        String username;
        while (true) {
            System.out.print("Username: ");
            username = scanner.nextLine();
            if (username.matches("[a-zA-Z0-9]+")) {
                break;
            } else {
                System.out.println("Username can only contain alphabet characters and numbers. Please try again.");
            }
        }

        String password;
        while (true) {
            System.out.print("Password: ");
            password = scanner.nextLine();
            if (password.matches("^(?=.*[a-zA-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")) {
                break;
            } else {
                System.out.println("Password must be at least 8 characters long, and contain at least one letter, one number, and one special character. Please try again.");
            }
        }

        String rePwd;
        while (true) {
            System.out.print("Confirm Password: ");
            rePwd = scanner.nextLine();
            if (rePwd.equals(password)) {
                break;
            } else {
                System.out.println("Passwords do not match. Please try again.");
            }
        }

        String role;
        while (true) {
            System.out.print("Role (Admin/Public): ");
            role = scanner.nextLine();
            if (role.equalsIgnoreCase("Admin") || role.equalsIgnoreCase("Public")) {
                break;
            } else {
                System.out.println("Role must be either 'Admin' or 'Public'. Please try again.");
            }
        }

        return new User(fName, lName, email, username, password, role);
    }

    private static User login(Scanner scanner) {
        System.out.println("*****************************************************************");
        System.out.println("*                   Welcome to the login page                   *");
        System.out.println("*****************************************************************");
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                System.out.println("Login successful. Welcome back, " + user.getFName() + "!");
                return user;
            }
        }

        System.out.println("Invalid credentials. Please try again.");
        return null;
    }

    static Donation donation = new Donation();

    public static void menuAfterLogin(Scanner scanner, User user) {
        boolean logout = false;

        while (!logout) {
            System.out.println("*****************************************************************");
            System.out.println("*                          MAIN MENU                            *");
            System.out.println("*****************************************************************");
            System.out.println("Enter 1 for Forum Section.");
            System.out.println("Enter 2 for Volunteer Section.");
            System.out.println("Enter 3 for Course Section.");
            System.out.println("Enter 4 for Donation Section.");
            System.out.println("Enter 5 for FAQ Section.");
            System.out.println("Enter 6 for Profile Information.");
            System.out.println("Enter 7 to log out.");
            System.out.println("-----------------------------------------------------------------");
            System.out.print("Please enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    if (user.getRole().equalsIgnoreCase("Admin")) {
                        forum.adminMenu();
                    } else if (user.getRole().equalsIgnoreCase("Public")) {
                        forum.publicMenu();
                    } else {
                        System.out.println("Invalid role!");
                    }
                    break;
                case "2":
                    if (user.getRole().equalsIgnoreCase("Admin")) {
                        missionMenu.adminMenu();
                    } else if (user.getRole().equalsIgnoreCase("Public")) {
                        missionMenu.publicMenu(user);
                    } else {
                        System.out.println("Invalid role!");
                    }
                    break;
                case "3":
                    if (user.getRole().equalsIgnoreCase("Admin")) {
                        courseMenu.adminMenu();
                    } else if (user.getRole().equalsIgnoreCase("Public")) {
                        courseMenu.publicMenu();
                    } else {
                        System.out.println("Invalid role!");
                    }
                    break;
                case "4":
                    if (user.getRole().equalsIgnoreCase("Admin")) {
                        donation.adminMenu();
                    } else if (user.getRole().equalsIgnoreCase("Public")) {
                        donation.publicMenu();
                    } else {
                        System.out.println("Invalid role!");
                    }
                    break;
                case "5":
                    if (user.getRole().equalsIgnoreCase("Admin")) {
                        faqMenu.adminMenu();
                    } else if (user.getRole().equalsIgnoreCase("Public")) {
                        faqMenu.publicMenu();
                    } else {
                        System.out.println("Invalid role!");
                    }
                    break;
                case "6":
                    user.displayUserDetails();
                    break;
                case "7":
                    System.out.println("Logging out...");
                    logout = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
}

