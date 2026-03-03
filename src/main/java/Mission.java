import java.util.ArrayList;
import java.time.LocalDateTime;

public class Mission {
    private String title;
    private String description;
    private int targetParticipant;
    private int participantCount;
    private ArrayList<String> applicants;
    private String sharedBy;
    private LocalDateTime timeShared;

    public Mission(String title, String description, int targetParticipant) {
        this.title = title;
        this.description = description;
        this.targetParticipant = targetParticipant;
        this.participantCount = 0 ; 
        this.applicants = new ArrayList<>();
        this.sharedBy = null;
        this.timeShared = null;
    }

    // Getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getTargetParticipant() {
        return targetParticipant;
    }

    public void setTargetParticipant(int targetParticipant) {
        this.targetParticipant = targetParticipant;
    }
    
    public int getParticipantCount() {
        return participantCount;
    }
   
    public ArrayList<String> getApplicants() {
        return applicants;
    }
    
    public ArrayList<String> setApplicants() {
        return applicants;
    }
    
    public void addApplicant(String applicant) {
        this.applicants.add(applicant);
        this.participantCount++;
    }
    
    public void setSharedBy(String sharedBy) {
        this.sharedBy = sharedBy;
        this.timeShared = LocalDateTime.now();
    }

    public String getSharedBy() {
        return sharedBy;
    }

    public LocalDateTime getTimeShared() {
        return timeShared;
    }
    
    public String toString() {
        if (sharedBy == null) {
            return "Title: " + title + "\nDescription: " + description + "\nTarget Participants: " + getTargetParticipant() + "\nCurrent Participants: " + getParticipantCount();
        } else {
            return "Shared by: " + sharedBy + "\nShared on: " + timeShared;
        }
    }
}

