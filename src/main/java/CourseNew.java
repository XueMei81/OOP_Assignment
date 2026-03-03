import java.util.List;

public class CourseNew {
    private String courseName;
    private String courseCode;
    private int credits;
    private List<CourseContent> courseContent;
    private String instructor;
    private boolean viewed;
    private boolean shared;
    private String sharedBy;

    public CourseNew(String courseName, String courseCode, int credits, List<CourseContent> courseContent, String instructor) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.credits = credits;
        this.courseContent = courseContent;
        this.instructor = instructor;
        this.viewed = false;
        this.shared = false;
        this.sharedBy = null;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getCredits() {
        return credits;
    }

    public List<CourseContent> getCourseContent() {
        return courseContent;
    }

    public String getInstructor() {
        return instructor;
    }

    public boolean isViewed() {
        return viewed;
    }
    
    public boolean isShared() {
        return shared;
    }
    
    public String getSharedBy() {
        return sharedBy;
    }
    
   public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }
    
    public void setCourseContent(List<CourseContent> courseContent){
        this.courseContent = courseContent;
    }

    public void setInstructor(String instructor){
        this.instructor = instructor;
    }
    
    public void setViewed(boolean viewed) {
        this.viewed = viewed;
    }
        
    public void setShared(boolean shared) {
        this.shared = shared;
    }
    
    public void setSharedBy(String sharedBy) {
        this.sharedBy = sharedBy;
    }

    @Override
    public String toString() {
        if (sharedBy == null) {
            return 
                    "Course Code: " + courseCode +
                    "\nCourse Name: " + courseName +
                    "\nCredits: " + credits + 
                    "\nCourse Content: " + courseContent +
                    "\nInstructor: " + instructor;
        } else  {
            return 
                    "Course Code: " + courseCode +
                    "\nCourseName: " + courseName + 
                    "\nCredits: " + credits +
                    "\nCourse Content: " + courseContent +
                    "\nInstructor: " + instructor + 
                    "\nSharedBy " + sharedBy;
        }
    }
} 