import java.util.ArrayList;
import java.util.List;

public class User {
    private String fName;
    private String lName;
    private String email;
    private String username;
    private String password;
    private String role;
    private ArrayList<Post> userPosts;
    private ArrayList<FAQ> Faq;
    private ArrayList<Mission> userMissions;
    private ArrayList<Mission> sharedMissions;
    private List<CourseNew> courses;

    public User(String fName, String lName, String email, String username, String password, String role) {
        this.fName = fName;
        this.lName = lName;
        this.email = email;
        this.username = username;
        this.password = password;
        this.role = role;
        this.userPosts = new ArrayList<>();
        this.Faq = new ArrayList<>();
        this.userMissions = new ArrayList<>();
        this.sharedMissions = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public String getFName() {
        return fName;
    }

    public String getLName() {
        return lName;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public ArrayList<Post> getUserPosts() {
        return userPosts;
    }

    public void addPost(Post post) {
        userPosts.add(post);
    }

    public boolean hasPost(Post post) {
        return userPosts.contains(post);
    }

    public ArrayList<FAQ> getFAQs() {
        return Faq;
    }

    public void addFAQ(FAQ faq) {
        Faq.add(faq);
    }

    public boolean hasFAQ(FAQ faq) {
        return Faq.contains(faq);
    }

    public ArrayList<Mission> getSharedMissions() {
        return this.sharedMissions;
    }

    public void addSharedMission(Mission mission) {
        this.sharedMissions.add(mission);
    }
    
    public void addCourse(CourseNew course) {
        courses.add(course);
    }

    public List<CourseNew> getCourses() {
        return courses;
    }
    
    // Display user details
    public void displayUserDetails() {
        System.out.println("User Details:");
        System.out.println("First Name: " + fName);
        System.out.println("Last Name: " + lName);
        System.out.println("Email: " + email);
        System.out.println("Username: " + username);
        System.out.println("Role: " + role);
    }
}
