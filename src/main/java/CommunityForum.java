import java.util.ArrayList;
import java.util.Scanner;

public class CommunityForum {
    private ArrayList<Post> posts = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void adminMenu() {
        int opNum;
        do {
            System.out.println();
            System.out.println();
            System.out.println("*****************************************************************");
            System.out.println("*                                                               *");
            System.out.println("ADMIN FORUM MENU:");
            System.out.println("   <1> View Post");
            System.out.println("   <2> Add Post");
            System.out.println("   <3> Edit Post");
            System.out.println("   <4> Delete Post");
            System.out.println("   <5> Update Post");
            System.out.println("   <6> Back");
            System.out.println("*****************************************************************");
            System.out.print("Please enter Your Option: ");
            opNum = Integer.parseInt(scanner.nextLine());
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");

            switch (opNum) {
                case 1:
                    viewPost(null);
                    break;
                case 2:
                    addPost();
                    break;
                case 3:
                    editPost();
                    break;
                case 4:
                    deletePost();
                    break;
                case 5:
                    updatePost();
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
            System.out.println("PUBLIC FORUM MENU:");
            System.out.println("   <1> View Post");
            System.out.println("   <2> Share Post");
            System.out.println("   <3> View Shared Posts");
            System.out.println("   <4> Back");
            System.out.println("*****************************************************************");
            System.out.print("Please enter Your Option: ");
            opNumP = Integer.parseInt(scanner.nextLine());
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");

            switch (opNumP) {
                case 1:
                    viewPost(null);
                    break;
                case 2:
                    sharePost();
                    break;
                case 3:
                    viewSharedPosts();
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

    private void viewPost(User user) {
        if (posts.isEmpty()){
            System.out.println("No post available");
        } else {
            for (Post post : posts) {
                System.out.println("*****************************************************************");
                System.out.println("*                                                               *");
                System.out.println(post);
                System.out.println("*                                                               *");
                System.out.println("*****************************************************************");
            }
        }
    }

    private void viewSharedPosts() {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();
        User currentUser = findUserByUsername(username);
        if (currentUser == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("*****************************************************************");
        System.out.println("*                     SHARED POSTS VIEW                         *");
        System.out.println("*****************************************************************");

        for (Post post : currentUser.getUserPosts()) {
            System.out.println("*****************************************************************");
            System.out.println("*                                                               *");
            System.out.println(post.toString());
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");
        }
    }

    private void addPost() {
        System.out.println("*****************************************************************");
        System.out.println("*                           ADD POST                            *");
        System.out.println("  Title :");
        String title = scanner.nextLine();
        System.out.println("  Content :");
        String content = scanner.nextLine();
        posts.add(new Post(title, content));
        System.out.println("Post added successfully.");
        System.out.println("*                                                               *");
        System.out.println("*****************************************************************");
    }

    private void editPost() {
        viewPost(null);
        System.out.println("*****************************************************************");
        System.out.println("*                          EDIT POST                            *");
        System.out.print("Enter the title of the post to edit: ");
        String titleInp = scanner.nextLine();
        for (Post post : posts) {
            if (post.getTitle().equals(titleInp)) {
                System.out.print("Enter new content: ");
                String newCon = scanner.nextLine();
                post.setContent(newCon);
                System.out.println("Post updated successfully.");
                System.out.println("*                                                               *");
                System.out.println("*****************************************************************");
                return;
            }
        }
        System.out.println("Post not found.");
        System.out.println("*                                                               *");
        System.out.println("*****************************************************************");
    }

    private void deletePost() {
        viewPost(null);
        System.out.println("*****************************************************************");
        System.out.println("*                          DELETE POST                          *");
        System.out.print("Enter the title of the post to delete: ");
        String titleInp = scanner.nextLine();
        for (Post post : posts) {
            if (post.getTitle().equals(titleInp)) {
                posts.remove(post);
                System.out.println("Post removed successfully.");
                System.out.println("*                                                               *");
                System.out.println("*****************************************************************");
                return;
            }
        }
        System.out.println("Post not found.");
        System.out.println("*                                                               *");
        System.out.println("*****************************************************************");
    }

    private void updatePost() {
        editPost();
    }

    private void sharePost() {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();
        User currentUser = findUserByUsername(username);
        if (currentUser == null) {
            System.out.println("User not found.");
            return;
        }

        if (posts.isEmpty()) {
            System.out.println("No posts to share.");
            return;
        }

        System.out.print("Enter the title of the post to share: ");
        String titleInp = scanner.nextLine();
        Post postToShare = null;
        for (Post post : posts) {
            if (post.getTitle().equals(titleInp)) {
                postToShare = post;
                break;
            }
        }

        if (postToShare == null) {
            System.out.println("Post not found.");
            return;
        }

        System.out.print("Enter the recipient's username: ");
        String recipientUsername = scanner.nextLine();
        User recipient = findUserByUsername(recipientUsername);
        if (recipient == null) {
            System.out.println("Recipient not found.");
            return;
        }

        Post sharedPost = new Post(postToShare.getTitle(), postToShare.getContent());
        sharedPost.setSharedBy(currentUser.getUsername());
        recipient.addPost(sharedPost);

        System.out.println("Post shared successfully.");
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
