import java.util.ArrayList;
import java.util.Scanner;

public class FAQMenu {

    private ArrayList<FAQ> faqs = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void adminMenu() {
        int opNum;
        do {
            System.out.println();
            System.out.println();
            System.out.println("*****************************************************************");
            System.out.println("*                                                               *");
            System.out.println("ADMIN FAQ MENU:");
            System.out.println("   <1> View FAQ");
            System.out.println("   <2> Add FAQ");
            System.out.println("   <3> Edit FAQ");
            System.out.println("   <4> Delete FAQ");
            System.out.println("   <5> Update FAQ");
            System.out.println("   <6> Back");
            System.out.println("*****************************************************************");
            System.out.print("Please enter Your Option: ");
            opNum = Integer.parseInt(scanner.nextLine());
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");

            switch (opNum) {
                case 1:
                    viewFAQ();
                    break;
                case 2:
                    addFAQ();
                    break;
                case 3:
                    editFAQ();
                    break;
                case 4:
                    deleteFAQ();
                    break;
                case 5:
                    updateFAQ();
                    break;
                case 6:
                    System.out.println("Returning to main menu.");
                    break;
                default:
                    System.out.println("Invalid option! Please try again.");
                    break;
            }
        } while (opNum <= 5 && opNum >= 1);
    }

    public void publicMenu() {
        int opNumP;
        do {
            System.out.println();
            System.out.println();
            System.out.println("*****************************************************************");
            System.out.println("*                                                               *");
            System.out.println("PUBLIC FAQ MENU:");
            System.out.println("   <1> View FAQ");
            System.out.println("   <2> Share FAQ");
            System.out.println("   <3> View Shared FAQ");
            System.out.println("   <4> Back");
            System.out.println("*****************************************************************");
            System.out.print("Please enter Your Option: ");
            opNumP = Integer.parseInt(scanner.nextLine());
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");

            switch (opNumP) {
                case 1:
                    viewFAQ();
                    break;
                case 2:
                    shareFAQ();
                    break;
                case 3:
                    viewSharedFAQ();
                    break;
                case 4:
                    System.out.println("Returning to main menu.");
                    break;
                default:
                    System.out.println("Invalid option! Please try again.");
                    break;
            }
        } while (opNumP <= 3 && opNumP >= 1);
    }

    private void viewFAQ() {
        if (faqs.isEmpty()) {
            System.out.println("No FAQ available");
        } else {
            for (FAQ faq : faqs) {
                System.out.println("*****************************************************************");
                System.out.println("*                                                               *");
                System.out.println(faq);
                System.out.println("*                                                               *");
                System.out.println("*****************************************************************");
            }
        }
    }

    private void viewSharedFAQ() {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();
        User currentUser = findUserByUsername(username);
        if (currentUser == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("*****************************************************************");
        System.out.println("*                     SHARED FAQ VIEW                           *");
        System.out.println("*****************************************************************");

        for (FAQ faq : currentUser.getFAQs()) {
            System.out.println("*****************************************************************");
            System.out.println("*                                                               *");
            System.out.println(faq.toString());
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");
        }
    }

    private void addFAQ() {
        System.out.println("*****************************************************************");
        System.out.println("*                           ADD FAQ                             *");
        System.out.print("  Question : ");
        String question = scanner.nextLine();
        System.out.print("  Answer : ");
        String answer = scanner.nextLine();
        faqs.add(new FAQ(question, answer));
        System.out.println("FAQ added successfully.");
        System.out.println("*                                                               *");
        System.out.println("*****************************************************************");
    }

    private void editFAQ() {
        viewFAQ();
        System.out.println("*****************************************************************");
        System.out.println("*                          EDIT FAQ                             *");
        System.out.print("Enter the question of the FAQ to edit: ");
        String questionInp = scanner.nextLine();
        for (FAQ faq : faqs) {
            if (faq.getQuestion().equals(questionInp)) {
                System.out.print("Enter new answer: ");
                String newAnswer = scanner.nextLine();
                faq.setAnswer(newAnswer);
                System.out.println("FAQ updated successfully.");
                System.out.println("*                                                               *");
                System.out.println("*****************************************************************");
                return;
            }
        }
        System.out.println("FAQ not found.");
        System.out.println("*                                                               *");
        System.out.println("*****************************************************************");
    }

    private void updateFAQ(){
        editFAQ();
    }
    
    private void deleteFAQ() {
        viewFAQ();
        System.out.println("*****************************************************************");
        System.out.println("*                          DELETE FAQ                           *");
        System.out.print("Enter the question of the FAQ to delete: ");
        String questionInp = scanner.nextLine();
        for (FAQ faq : faqs) {
            if (faq.getQuestion().equals(questionInp)) {
                faqs.remove(faq);
                System.out.println("FAQ removed successfully.");
                System.out.println("*                                                               *");
                System.out.println("*****************************************************************");
                return;
            }
        }
        System.out.println("FAQ not found.");
        System.out.println("*                                                               *");
        System.out.println("*****************************************************************");
    }

    private void shareFAQ() {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();
        User currentUser = findUserByUsername(username);
        if (currentUser == null) {
            System.out.println("User not found.");
            return;
        }

        if (faqs.isEmpty()) {
            System.out.println("No FAQs to share.");
            return;
        }

        System.out.print("Enter the question of the FAQ to share: ");
        String questionInp = scanner.nextLine();
        FAQ faqToShare = null;
        for (FAQ faq : faqs) {
            if (faq.getQuestion().equals(questionInp)) {
                faqToShare = faq;
                break;
            }
        }

        if (faqToShare == null) {
            System.out.println("FAQ not found.");
            return;
        }

        System.out.print("Enter the recipient's username: ");
        String recipientUsername = scanner.nextLine();
        User recipient = findUserByUsername(recipientUsername);
        if (recipient == null) {
            System.out.println("Recipient not found.");
            return;
        }

        FAQ sharedFAQ = new FAQ(faqToShare.getQuestion(), faqToShare.getAnswer());
        sharedFAQ.setSharedBy(currentUser.getUsername());
        recipient.addFAQ(sharedFAQ);

        System.out.println("FAQ shared successfully.");
    }

    private User findUserByUsername(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void addFAQ(FAQ faq) {
        faqs.add(faq);
    }

}