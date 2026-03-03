import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CourseMenu {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<CourseNew> courseList = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    public void adminMenu() {
        boolean adminQuit = false;
        while (!adminQuit) {
                System.out.println();
                System.out.println("*****************************************************************");
                System.out.println("*                        ADMIN MENU                             *");
                System.out.println("*****************************************************************");
                System.out.println("   <1> Add Course");
                System.out.println("   <2> View Course");
                System.out.println("   <3> Delete Course");
                System.out.println("   <4> Edit Course");
                System.out.println("   <5> Update Course");
                System.out.println("   <6> Back");
                System.out.println("*****************************************************************");
                System.out.print("Please enter Your Option:");
                String opNum = scanner.nextLine();
                System.out.println("*                                                               *");
                System.out.println("*****************************************************************");

        switch (opNum) {
            case "1" -> addCourse();
            case "2" -> viewCourse();
            case "3" -> deleteCourse();
            case "4" -> editCourse();
            case "5" -> updateCourse();
            case "6" -> {
                System.out.println("Returning to main menu.");
                adminQuit = true;
                }
            default -> System.out.println("Invalid option! Please try again.");
            }
        }
    }

    public void publicMenu() {
        boolean publicQuit = false;
        while (!publicQuit) {
                System.out.println();
                System.out.println("*****************************************************************");
                System.out.println("*                        PUBLIC MENU                            *");
                System.out.println("*****************************************************************");
                System.out.println("   <1> View Course");
                System.out.println("   <2> Search Course");
                System.out.println("   <3> Share Course");
                System.out.println("   <4> View Shared Course");
                System.out.println("   <5> Back");
                System.out.println("-----------------------------------------------------------------");
                System.out.print("Please enter Your Option:");
                String opNumP = scanner.nextLine();
                System.out.println("-----------------------------------------------------------------");

        switch (opNumP) {
            case "1" -> viewCourse();
            case "2" -> searchCourse();
            case "3" -> shareCourse();
            case "4" -> viewSharedCourse();
            case "5" -> {
                System.out.println("Returning to main menu.");
                publicQuit = true;
                }
            default -> System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private void addCourse() {
                System.out.println("*****************************************************************");
                System.out.println("*                          ADD COURSE                        *");
                System.out.println("*****************************************************************");
                System.out.print("Enter course code:");
                String courseCode = scanner.nextLine();
                System.out.print("Enter course name:");
                String courseName = scanner.nextLine();
                System.out.print("Enter credits:");
        int credits = Integer.parseInt(scanner.nextLine());
                System.out.println("Enter course content:");
                List<CourseContent> courseContent = new ArrayList<>();
        boolean addMoreContent = true;
        while (addMoreContent) {
                System.out.print("    Enter Course Content Title: ");
                String contentTitle = scanner.nextLine();
                System.out.print("    Enter Course Content Description: ");
                String contentDescription = scanner.nextLine();
                System.out.print("    Enter Course Content Reference: ");
                String contentReference = scanner.nextLine();
                courseContent.add(new CourseContent(contentTitle, contentDescription, contentReference));

        while (true) {
                System.out.print("Do you want to add more content? (yes/no): ");
                String userResponse = scanner.nextLine().trim().toLowerCase();
        if ("yes".equals(userResponse)) {
                addMoreContent = true;
            break;
}       else if ("no".equals(userResponse)) {
                addMoreContent = false;
            break;
}       else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");
    }
}
    }
                System.out.print("Enter instructor:");
                String instructor = scanner.nextLine();

                CourseNew newCourse = new CourseNew(courseName, courseCode, credits, courseContent, instructor);
                courseList.add(newCourse);
                System.out.println("Course added successfully.");
}

    private void viewCourse() {
                System.out.println("*****************************************************************");
                System.out.println("*                          VIEW COURSE                        *");
                System.out.println("*****************************************************************");
        if (courseList.isEmpty()) {
                System.out.println("No courses available.");
    }   else {
                System.out.println("List of courses:");
                System.out.println("-----------------------------------------------------------------");
        for (CourseNew course : courseList) {
                System.out.println("Course Code:" + course.getCourseCode());
                System.out.println("Course Name:" + course.getCourseName());
                System.out.println("Course Credits:" + course.getCredits());
                System.out.println("Instructor: " + course.getInstructor());
                course.setViewed(true);
}
    }
}

    private void deleteCourse() {
                System.out.println("*****************************************************************");
                System.out.println("*                          DELETE COURSE                        *");
                System.out.println("*****************************************************************");
                System.out.print("Enter course code to delete:");
                String courseCode = scanner.nextLine();
        for (int i = 0; i < courseList.size(); i++) {
                CourseNew course = courseList.get(i);
        if (course.getCourseCode().equalsIgnoreCase(courseCode)) {
                courseList.remove(i);
                System.out.println("Course deleted successfully");
            return;
}
    }
                System.out.println("Course with code " + courseCode + " not found.");
}
    
    private void editCourse() {
                System.out.println("*****************************************************************");
                System.out.println("*                          EDIT COURSE                          *");
                System.out.println("*****************************************************************");
                System.out.print("Enter course code to edit:");
                String courseCode = scanner.nextLine();
        for (CourseNew course : courseList) {
        if (course.getCourseCode().equalsIgnoreCase(courseCode)) {
                System.out.println("Editing course: " + courseCode);
                System.out.print("Enter new course name : ");
                String newName = scanner.nextLine();
        if (!newName.isEmpty()) {
                course.setCourseName(newName);
}
                System.out.print("Enter new credits : ");
                String newCredits = scanner.nextLine();
        if (!newCredits.isEmpty()) {
                course.setCredits(Integer.parseInt(newCredits));
}
                System.out.print("Enter new instructor : ");
                String newInstructor = scanner.nextLine();
        if (!newInstructor.isEmpty()) {
                course.setInstructor(newInstructor);
}
                System.out.println("Course edited successfully.");
            return;
}
        }
                System.out.println("Course with code " + courseCode + " not found.");
}

    private void updateCourse() {
                System.out.println("*****************************************************************");
                System.out.println("*                          UPDATE COURSE                        *");
                System.out.println("*****************************************************************");
                System.out.print("Enter course code to update: ");
                String courseCode = scanner.nextLine();

        for (CourseNew course : courseList) {
        if (course.getCourseCode().equalsIgnoreCase(courseCode)) {
                System.out.println("Updating content for course: " + courseCode);

                List<CourseContent> courseContent = course.getCourseContent();
        for (CourseContent content : courseContent) {
                System.out.println("Updating content: " + content.getContentTitle());

                System.out.print("Enter new description: ");
                String newDescription = scanner.nextLine();
        if (!newDescription.isEmpty()) {
                content.setContentDescription(newDescription);
}
                 System.out.print("Enter new reference: ");
                String newReference = scanner.nextLine();
        if (!newReference.isEmpty()) {
                content.setContentReference(newReference);
}
    }
                System.out.println("Course content updated successfully.");
            return;
}
    }
                System.out.println("Course with code " + courseCode + " not found.");
    }

    private void searchCourse() {
                System.out.println("*****************************************************************");
                System.out.println("*                          SEARCH COURSE                        *");
                System.out.println("*****************************************************************");
                System.out.print("Enter course code to search:");
                String courseCode = scanner.nextLine();
        boolean found = false;
        for (CourseNew course : courseList) {
        if (course.getCourseCode().equalsIgnoreCase(courseCode)) {
                System.out.println("Course found:");
                System.out.println("Course Code: " + course.getCourseCode());
                System.out.println("Course Name: " + course.getCourseName());
                System.out.println("Credits: " + course.getCredits());
                System.out.println("Course Content: " + course.getCourseContent());
                System.out.println("Instructor: " + course.getInstructor());
                found = true;
            break;
                }
            }
        if (!found) {
                System.out.println("Course with code '" + courseCode + "' not found.");
        }
    }

    private void shareCourse() {
                System.out.print("Enter your username: ");
                String username = scanner.nextLine();
                User currentUser = findUserByUsername(username);
        if (currentUser == null) {
                System.out.println("User not found.");
            return;
    }
        if (courseList.isEmpty()) {
                System.out.println("No courses to share.");
            return;
    }
                System.out.println("*****************************************************************");
                System.out.println("*                          SHARE COURSE                        *");
                System.out.println("*****************************************************************");
                System.out.print("Enter the course code to share: ");
                String courseInp = scanner.nextLine();
                CourseNew courseToShare = null;
        for (CourseNew course : courseList) {
        if (course.getCourseCode().equalsIgnoreCase(courseInp) || course.getCourseName().equalsIgnoreCase(courseInp)) {
                courseToShare = course;
            break;
        }
    }
        if (courseToShare == null) {
                System.out.println("Course not found.");
            return;
    }
                System.out.print("Enter the recipient's username: ");
                String recipientUsername = scanner.nextLine();
                User recipient = findUserByUsername(recipientUsername);
        if (recipient == null) {
                System.out.println("Recipient not found.");
            return;
    }
        CourseNew sharedCourse = new CourseNew(courseToShare.getCourseName(), courseToShare.getCourseCode(),
                                               courseToShare.getCredits(), courseToShare.getCourseContent(),
                                               courseToShare.getInstructor());
                sharedCourse.setShared(true);
                sharedCourse.setSharedBy(currentUser.getUsername());
                recipient.addCourse(sharedCourse); // Ensure you have an `addCourse` method in the `User` class.
                System.out.println("Course shared successfully.");
}

    private void viewSharedCourse(){
                System.out.print("Enter your username: ");
                String username = scanner.nextLine();
                User currentUser = findUserByUsername(username);
        if (currentUser == null) {
                System.out.println("User not found.");
            return;
        }
                System.out.println("*****************************************************************");
                System.out.println("*                      VIEW SHARED COURSES                     *");
                System.out.println("*****************************************************************");

        boolean foundSharedCourse = false;
        for (CourseNew course : currentUser.getCourses()) {
        if (course.isShared()) {
                foundSharedCourse = true;
                System.out.println("-----------------------------------------------------------------");
                System.out.println("*                                                               *");
                System.out.println(course.toString());
                System.out.println("*                                                               *");
                System.out.println("*****************************************************************");
        }
    }
        if (!foundSharedCourse) {
                System.out.println("No shared courses found.");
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
    
    public static List<CourseNew> getCourses() {
            return courseList;
    }

    public long countViewedCourses() {
            return courseList.stream().filter(CourseNew::isViewed).count();
    }

    public int countTotalCourses() {
            return courseList.size();
    }
}