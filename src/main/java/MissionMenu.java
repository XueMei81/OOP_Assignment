import java.util.ArrayList;
import java.util.Scanner;

public class MissionMenu {
    private static ArrayList<Mission> missions = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private ArrayList<User> users = new ArrayList<>();

    public void adminMenu() {
        boolean adminQuit = false;
        while (!adminQuit) {
            System.out.println();
            System.out.println("*****************************************************************");
            System.out.println("*                       MISSION ADMIN MENU                      *");
            System.out.println("*****************************************************************");
            System.out.println("   <1> View Missions");
            System.out.println("   <2> Post Mission");
            System.out.println("   <3> Update Mission");
            System.out.println("   <4> Edit Mission");
            System.out.println("   <5> Delete Mission");
            System.out.println("   <6> View Applications");
            System.out.println("   <7> Back");
            System.out.println("-----------------------------------------------------------------");
            System.out.print("Please enter Your Option: ");
            String opNum = scanner.nextLine();
            System.out.println("-----------------------------------------------------------------");

            switch (opNum) {
                case "1":
                    viewMissions();
                    break;
                case "2":
                    postMission();
                    break;
                case "3":
                    updateMission();
                    break;
                case "4":
                    editMission();
                    break;
                case "5":
                    deleteMission();
                    break;
                case "6":
                    viewApplications();
                    break;
                case "7":
                    System.out.println("Returning to main menu.");
                    adminQuit = true;
                    break;
                default:
                    System.out.println("Invalid option! Please try again.");
                    break;
            }
        }
    }

    private void viewMissions() {
        if (missions.isEmpty()) {
            System.out.println("No mission available");
        } else {
            System.out.println("List of missions:");
            System.out.println("-----------------------------------------------------------------");
            for (Mission mission : missions) {
                System.out.println("Title: " + mission.getTitle());
                System.out.println("Description: " + mission.getDescription());
                System.out.println("Target Participants: " + mission.getTargetParticipant());
                System.out.println("Current Participants: " + mission.getParticipantCount());
            }
        }
    }

    private void postMission() {
        System.out.println("*****************************************************************");
        System.out.println("*                          ADD MISSION                          *");
        System.out.println("*****************************************************************");
        System.out.print("Enter mission title: ");
        String title = scanner.nextLine();
        System.out.print("Enter mission description: ");
        String description = scanner.nextLine();
        System.out.print("Enter target number of participants: ");
        int targetParticipant = Integer.parseInt(scanner.nextLine());
        missions.add(new Mission(title, description, targetParticipant));
        System.out.println("Mission posted successfully.");
    }

    private void updateMission() {
        System.out.println("*****************************************************************");
        System.out.println("*                         UPDATE MISSION                        *");
        System.out.println("*****************************************************************");
        System.out.print("Enter mission title to update: ");
        String title = scanner.nextLine();
        System.out.print("Enter new mission description: ");
        String description = scanner.nextLine();
        for (Mission mission : missions) {
            if (mission.getTitle().equals(title)) {
                mission.setDescription(description);
                System.out.println("Mission updated successfully.");
                return;
            }
        }
        System.out.println("Mission not found.");
    }

    private void editMission() {
        System.out.println("*****************************************************************");
        System.out.println("*                          EDIT MISSION                         *");
        System.out.println("*****************************************************************");
        System.out.print("Enter mission title to edit: ");
        String title = scanner.nextLine();
        System.out.print("Enter new mission description: ");
        String description = scanner.nextLine();
        for (Mission mission : missions) {
            if (mission.getTitle().equals(title)) {
                mission.setDescription(description);
                System.out.println("Mission edited successfully.");
                return;
            }
        }
        System.out.println("Mission not found.");
    }

    private void deleteMission() {
        System.out.println("*****************************************************************");
        System.out.println("*                        DELETE MISSION                         *");
        System.out.println("*****************************************************************");
        System.out.print("Enter mission title to delete: ");
        String title = scanner.nextLine();
        for (Mission mission : missions) {
            if (mission.getTitle().equals(title)) {
                missions.remove(mission);
                System.out.println("Mission deleted successfully.");
                return;
            }
        }
        System.out.println("Mission not found.");
    }

    public void publicMenu(User currentUser) {
        boolean publicQuit = false;
        while (!publicQuit) {
            System.out.println();
            System.out.println("*****************************************************************");
            System.out.println("*                      MISSION PUBLIC MENU                      *");
            System.out.println("*****************************************************************");
            System.out.println("   <1> View Missions");
            System.out.println("   <2> Apply for Mission");
            System.out.println("   <3> View Applications");
            System.out.println("   <4> Share Mission");
            System.out.println("   <5> View Shared Missions");
            System.out.println("   <6> Back");
            System.out.println("-----------------------------------------------------------------");
            System.out.print("Please enter Your Option: ");
            String opNumP = scanner.nextLine();
            System.out.println("-----------------------------------------------------------------");

            switch (opNumP) {
                case "1":
                    viewMissions();
                    break;
                case "2":
                    applyForMission(currentUser.getUsername());
                    break;
                case "3":
                    viewApplications();
                    break;
                case "4":
                    shareMission();
                    break;
                case "5":
                    viewSharedMissions();
                    break;
                case "6":
                    System.out.println("Returning to main menu.");
                    publicQuit = true;
                    break;
                default:
                    System.out.println("Invalid option! Please try again.");
                    break;
            }
        }
    }

    private void applyForMission(String applicant) {
        System.out.println("*****************************************************************");
        System.out.println("*                         APPLY MISSION                         *");
        System.out.println("*****************************************************************");
        System.out.print("Enter mission title to apply for: ");
        String title = scanner.nextLine();
        for (Mission mission : missions) {
            if (mission.getTitle().equals(title)) {
                mission.addApplicant(applicant);
                System.out.println("Application submitted successfully.");
                return;
            }
        }
        System.out.println("Mission not found.");
    }

    private void viewApplications() {
        System.out.println("*****************************************************************");
        System.out.println("*                        APPLICANTS LIST                        *");
        System.out.println("*****************************************************************");
        System.out.print("Enter mission title to view applications: ");
        String title = scanner.nextLine();
        for (Mission mission : missions) {
            if (mission.getTitle().equals(title)) {
                ArrayList<String> applicants = mission.getApplicants();
                if (applicants.isEmpty()) {
                    System.out.println("No applications for this mission yet.");
                } else {
                    System.out.println("Applications for mission '" + title + "':");
                    for (String applicant : applicants) {
                        System.out.println("- " + applicant);
                    }
                }
                return;
            }
        }
        System.out.println("Mission not found.");
    }

    private void shareMission() {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();
        User currentUser = findUserByUsername(username);
        if (currentUser == null) {
            System.out.println("User not found.");
            return;
        }

        if (missions.isEmpty()) {
            System.out.println("No missions to share.");
            return;
        }

        System.out.println("*****************************************************************");
        System.out.println("*                        SHARE MISSION                          *");
        System.out.println("*****************************************************************");
        System.out.print("Enter mission title to share: ");
        String title = scanner.nextLine();
        Mission missionToShare = null;
        for (Mission mission : missions) {
            if (mission.getTitle().equals(title)) {
                missionToShare = mission;
                break;
            }
        }

        if (missionToShare == null) {
            System.out.println("Mission not found.");
            return;
        }

        System.out.print("Enter the recipient's username: ");
        String recipientUsername = scanner.nextLine();
        User recipient = findUserByUsername(recipientUsername);
        if (recipient == null) {
            System.out.println("Recipient not found.");
            return;
        }

        Mission sharedMission = new Mission(missionToShare.getTitle(), missionToShare.getDescription(), missionToShare.getTargetParticipant());
        sharedMission.setSharedBy(currentUser.getUsername());
        recipient.addSharedMission(sharedMission);
        
        System.out.println("Mission shared successfully.");
    }

    private void viewSharedMissions() {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();
        User currentUser = findUserByUsername(username);
        if (currentUser == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("*****************************************************************");
        System.out.println("*                     SHARED MISSIONS VIEW                      *");
        System.out.println("*****************************************************************");

        ArrayList<Mission> sharedMissions = currentUser.getSharedMissions();
        if (sharedMissions.isEmpty()) {
            System.out.println("No shared missions.");
        } else {
            for (Mission sharedMission : sharedMissions) {
                for (Mission mission : missions) {
                    if (mission.getTitle().equals(sharedMission.getTitle())) {
                        System.out.println("Title: " + mission.getTitle());
                        System.out.println("Description: " + mission.getDescription());
                        System.out.println("Target Participants: " + mission.getTargetParticipant());
                        System.out.println("Current Participants: " + mission.getParticipantCount());
                        System.out.println(sharedMission.toString());
                    }
                }
            }
        }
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
}