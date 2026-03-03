import java.time.LocalDateTime;

public class FAQ {
    private String question;
    private String answer;
    private LocalDateTime timePosted;
    private String sharedBy;
    private LocalDateTime timeShared;

    public FAQ(String question, String answer) {
        this.question = question;
        this.answer = answer;
        this.timePosted = LocalDateTime.now();
        this.sharedBy = null;
        this.timeShared = null;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    public LocalDateTime getTimePosted() {
        return timePosted;
    }

    public void setSharedBy(String sharedBy) {
        this.sharedBy = sharedBy;
        this.timeShared = LocalDateTime.now();
    }

    public void setAnswer(String answer) {
        this.answer = answer;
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
            return "Question: " + question + "\nAnswer: " + answer + "\nPosted on: " + timePosted;
        } else  {
            return "Question: " + question + "\nAnswer: " + answer + "\nPosted on: " + timePosted + "\nShared by: " + sharedBy + " \non: " + timeShared;
        }
    }
}