public class DonationAL {
    private String title;
    private String content;
    private String author;
    private String type;
    private int current;
    private int target;
    private String sharedto;
    private String sharedby;
    
    public DonationAL(String title, String content, String author, String type, int current, int target, String sharedto, String sharedby) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.type = type;
        this.current = current;
        this.target = target;
        this.sharedto = sharedto;
        this.sharedby = sharedby;
    }

    public String gettitle() {
        return title;
    }

    public String getcontent() {
        return content;
    }

    public String getauthor() {
        return author;
    }

    public String gettype() {
        return type;
    }
  
    public int getcurrent(){
        return current;
    }
    
    public int gettarget() {
        return target;
    }

    public String getsharedto(){
        return sharedto;
    }

    public String getsharedby(){
        return sharedby;
    }
    
    public void settitle(String title) {
        this.title = title;
    }

    public void setcontent(String content) {
        this.content = content;
    }

    public void setauthor(String author) {
        this.author = author;
    }

    public void settype(String type) {
        this.type = type;
    }

    public void setcurrent(int current){
        this.current = current;
    }
    
    public void settarget(int target) {
        this.target = target;
    }

    public void setSharedTo(String sharedto){
        this.sharedto = sharedto;
    }

    public void setSharedBy(String sharedby){
        this.sharedby = sharedby;
    }

    @Override
    public String toString() {
        if(sharedto == null && sharedby == null){
            return "* Title: '" + title + "'\n" +
                    "* Content: '" + content + "'\n" +
                    "* Author: '" + author + "'\n" +
                    "* Type: '" + type + "'\n" +
                    "* Current received donation: " + current + "\n" +
                    "* Donation Target: " + target + "\n";
        }
        else{
            return  "* Shared To: " + sharedto + "\n" +
                    "* Shared By: " + sharedby + "\n" +
                    "*                                                               *\n" +
                    "* Title: '" + title + "'\n" +
                    "* Content: '" + content + "'\n" +
                    "* Author: '" + author + "'\n" +
                    "* Type: '" + type + "'\n" +
                    "* Current received donation: " + current + "\n" +
                    "* Donation Target: " + target + "\n";
        }
    }
}
