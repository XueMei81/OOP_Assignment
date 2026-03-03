import java.time.LocalDateTime;

public class Post {
    private String title;
    private String content;
    private LocalDateTime timePosted;
    private String sharedBy;
    private LocalDateTime timeShared;

    public Post(String title, String content) {
        this.title = title;
        this.content = content;
        this.timePosted = LocalDateTime.now();
        this.sharedBy = null;
        this.timeShared = null;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getTimePosted() {
        return timePosted;
    }

    public void setSharedBy(String sharedBy) {
        this.sharedBy = sharedBy;
        this.timeShared = LocalDateTime.now();
    }

    public void setContent(String content) {
        this.content = content;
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
            return "Title: " + title + "\nContent: " + content + "\nPosted on: " + timePosted;
        } else {
            return "Title: " + title + "\nContent: " + content + "\nPosted on: " + timePosted + "\nShared by: " + sharedBy + "\nShared on: " + timeShared;
        }
    }
}
