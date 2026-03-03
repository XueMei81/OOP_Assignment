public class CourseContent {
    private String contentTitle;
    private String contentDescription;
    private String contentReference;

    public CourseContent(String contentTitle, String contentDescription, String contentReference) {
        this.contentTitle = contentTitle;
        this.contentDescription = contentDescription;
        this.contentReference = contentReference;
    }

    public String getContentTitle(){
        return contentTitle;
    }
    
    public String getContentDescription() {
        return contentDescription;
    }

    public String getContentReference() {
        return contentReference;
    }
    
    public void setContentTitle(String contentTitle){
        this.contentTitle = contentTitle;
    }
    
    public void setContentDescription(String contentDescription) {
        this.contentDescription = contentDescription;
    }
    
    public void setContentReference(String contentReference) {
        this.contentReference = contentReference;
    }
    
    @Override
    public String toString() {
        return "\n\tCourse Content Title: " + contentTitle + "\n\tCourse Content Description: " + contentDescription + "\n\tCourse Content Reference: " + contentReference;
    }
}
