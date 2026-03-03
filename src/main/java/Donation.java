import java.util.Random;
import java.util.ArrayList;
import java.util.Scanner;

public class Donation {
    private ArrayList<DonationAL> donations = new ArrayList<>();
    private ArrayList<DonationAL> shareddonations = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private int opNum; 
    private String norole = "No Role";
    
    public void adminMenu() {
        String adminrole = "Admin";
        boolean adminQuit = false;
        while (!adminQuit) {
            System.out.println();
            System.out.println();
            System.out.println("*****************************************************************");
            System.out.println("*                                                               *");
            System.out.println("*  ADMIN MENU:                                                  *");
            System.out.println("*     <1> View Donation                                         *");
            System.out.println("*     <2> Add Donation Post                                     *");
            System.out.println("*     <3> Edit Donation                                         *");
            System.out.println("*     <4> Delete Donation                                       *");
            System.out.println("*     <5> Back                                                  *");
            System.out.println("*                                                               *");
            System.out.print("*  Please enter Your Option: ");
            opNum = Integer.parseInt(scanner.nextLine());
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");
            System.out.println();

            switch (opNum) {
                case 1 -> viewDonation(adminrole);
                case 2 -> DonationPost();
                case 3 -> editDonation();
                case 4 -> adminDeleteDonation();
                case 5 -> {
                    System.out.println("Returning to main menu.");
                    adminQuit = true;
                }
                default -> System.out.println("Invalid option! Please try again.");
            }
        }
    }

    public void publicMenu() {
        String publicrole = "Public";
        boolean publicQuit = false;
        while (!publicQuit) {
            System.out.println();
            System.out.println();
            System.out.println("*****************************************************************");
            System.out.println("*                                                               *");
            System.out.println("*  PUBLIC MENU:                                                 *");
            System.out.println("*     <1> View Donation & Donate                                *");
            System.out.println("*     <2> Donation Post                                         *");
            System.out.println("*     <3> Share Donation                                        *");
            System.out.println("*     <4> View Shared Donation                                  *");
            System.out.println("*     <5> Back                                                  *");
            System.out.println("*                                                               *");
            System.out.print("* Please enter Your Option: ");
            opNum = Integer.parseInt(scanner.nextLine());
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");
            System.out.println();

            switch (opNum) {
                case 1 -> viewDonation(publicrole);
                case 2 -> DonationPost();
                case 3 -> shareDonation();
                case 4 -> viewSharedDonation();
                case 5 -> {
                    System.out.println("Returning to main menu.");
                    publicQuit = true;
                }
                default -> System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private void viewDonation(String role){
        if (donations.isEmpty()){
            System.out.println("No donations available");
            return;
        }else {
            for (DonationAL donation : donations) {//print every post with the progression bar
                double target = donation.gettarget();
                double current = donation.getcurrent();
                double progress = current / target * 100;
                System.out.println("*****************************************************************");
                System.out.println("*                                                               *");
                System.out.println(donation);
                ProgessionBar(progress);
                System.out.println("*                                                               *");
                System.out.println("*****************************************************************");
            }
        }

        if(role.equals("Public")){
            Donate();
        }
    }

    private void ProgessionBar(double progress){
        int progressx = (int) progress / 5; //5% per 'x'
        System.out.println("------------------------");//progression bar
        System.out.print("| "); 
        for(int i = 0; i<progressx; i++){
                System.out.print("x");
        }
        for(int i = 0, j = 20 - progressx; i < j; i++){
            System.out.print(" ");
        }
        System.out.format(" |  %.2f", progress);
        System.out.print("%\n");
        System.out.println("------------------------");
    }

    private void Donate(){
        System.out.println("Do you want to donate?");
        System.out.println("  <1> Yes");
        System.out.println("  <2> No");
        System.out.print("* Please enter Your Option: ");
        opNum = Integer.parseInt(scanner.nextLine());
        if(opNum == 1){
            System.out.print("Enter the title of the donation post that you want to donate to: ");
            String Title = scanner.nextLine();
            for (DonationAL donation : donations) {
                if (Title.equals(donation.gettitle())){
                    int donationamt = 0;
                    if(donation.gettype().equals("Money")){ 
                        System.out.println("*****************************************************************");
                        System.out.println("*                       MONETARY DONATION                       *");
                        System.out.println("*                                                               *");
                        System.out.println("*                                                               *");
                        System.out.print("* Your Name: ");
                        String donorname = scanner.nextLine();
                        System.out.print("* Email address: ");
                        String donoremail = scanner.nextLine();
                        System.out.print("* Bank Name: ");
                        String bankname = scanner.nextLine();
                        System.out.print("* Bank Account: ");
                        String bankacc = scanner.nextLine();
                        System.out.print("* Amount: $");
                        donationamt = Integer.parseInt(scanner.nextLine());
                        System.out.println("*                                                               *");
                        System.out.println("*****************************************************************");
                        System.out.println();
                        System.out.println("*****************************************************************");
                        System.out.println("*                     DONATION CONFIRMATION                     *"); 
                        System.out.println("*                                                               *");
                        System.out.println("* To:                                                           *");
                        System.out.println("*    Beneficiary: " + donation.getauthor());
                        System.out.println("*                                                               *");
                        System.out.println("* From:                                                         *");
                        System.out.println("*    Name: " + donorname);
                        System.out.println("*    Bank: " + bankname);
                        System.out.println("*    Account: " + bankacc);
                        System.out.println("*    Amount: $" + donationamt);
                        System.out.println("*                                                               *");
                        System.out.println("* Do you agree with this donation?                              *"); 
                        System.out.println("*   <1> Yes                                                     *");
                        System.out.println("*   <2> No                                                      *");
                        System.out.print("* Option: ");
                        opNum = Integer.parseInt(scanner.nextLine());
                        System.out.println("*                                                               *");
                        if(opNum == 1){
                            System.out.println("*     We have sent an OTP number to your email, please check    *");
                            System.out.println("*****************************************************************");
                        }
                        else{
                            System.out.println("*                      Transaction Abort.                       *");
                            System.out.println("*                                                               *");
                            System.out.println("*****************************************************************");
                            return;
                        }
                        System.out.println();
                        int otp = otp();
                        System.out.println("*****************************************************************"); 
                        System.out.println("*                            EMAIL                              *");
                        System.out.println("* To: " + donoremail);
                        System.out.println("* From: OOPgroup76@sd.taylors.edu.my");
                        System.out.println("*                                                               *");
                        System.out.println("* This is your OTP number: " + otp + "                                    *");
                        System.out.println("*                                                               *");
                        System.out.println("*****************************************************************");
                        System.out.println();
                        System.out.println("*****************************************************************");
                        System.out.println("*                     SECURITY VERIFICATION                     *"); 
                        System.out.println("*                                                               *");
                        boolean verification = false;
                        int tries = 3;
                        do{
                            System.out.print("* Enter the OTP sent to your email: ");
                            int verifyotp = Integer.parseInt(scanner.nextLine());
                            System.out.println("*                                                               *");
                            if (verifyotp == otp){
                                System.out.println("*                    Verification sucessful.                    *");
                                System.out.println("*          Thank you for your kindness and genorosity!          *");
                                System.out.println("*                                                               *");
                                System.out.println("*****************************************************************");
                                verification = true;
                            }
                            else{
                                tries--;
                                if(tries > 0){
                                    System.out.println("*              Invalid OTP. You have " + tries + " more tries.              *");
                                    System.out.println("*                                                               *");
                                }
                                else{
                                    System.out.println("*                      Transaction Abort.                       *");
                                    System.out.println("*                                                               *");
                                    System.out.println("*****************************************************************");
                                    return;
                                }
                            }
                        }while(!verification && tries > 0);
                    }

                    else{ 
                        System.out.println("*****************************************************************");
                        System.out.println("*                     NON-MONETARY DONATION                     *");
                        System.out.println("*                                                               *");
                        System.out.println("*                                                               *");
                        System.out.print("* Your Name: ");
                        String donorname = scanner.nextLine();
                        System.out.print("* Quantity of " + donation.gettype() + " to donate: ");
                        donationamt = Integer.parseInt(scanner.nextLine());
                        System.out.println("* Sending method: ");
                        System.out.println("*   Our address: 1, Jln Taylors, 47500 Subang Jaya, Selangor");
                        System.out.println("*   <1> Self sending");
                        System.out.println("*   <2> By postage/courier");
                        System.out.print("* Please enter Your Option: ");
                        opNum = Integer.parseInt(scanner.nextLine());
                        System.out.println("*                                                               *");
                        System.out.println("*                                                               *");
                        System.out.println("*****************************************************************");
                        System.out.println();
                        String date = null;
                        String postagecmp = null;
                        String donoradd = null;
                        if(opNum == 1){
                            System.out.println("*****************************************************************");
                            System.out.println("*                          SELF SENDING                         *");
                            System.out.println("*                                                               *");
                            System.out.print("* Sending Date (dd/mm/yyyy): ");
                            date = scanner.nextLine();
                            System.out.println("*                                                               *");
                            System.out.println("*****************************************************************");
                        }
                        else if(opNum == 2){
                            System.out.println("*****************************************************************");
                            System.out.println("*                     POSTAGE / COURIER                         *");
                            System.out.println("*                                                               *");
                            System.out.print("* Your address: ");
                            donoradd = scanner.nextLine();
                            System.out.print("* Postage service company of your choice: ");
                            postagecmp = scanner.nextLine();
                            System.out.print("* Sending Date (dd/mm/yyyy): ");
                            date = scanner.nextLine();
                            System.out.println("*                                                               *");
                            System.out.println("*****************************************************************");
                        }
                        else{
                            System.out.println("Invalid option.");
                            return;
                        }

                        System.out.println();
                        System.out.println("*****************************************************************");
                        System.out.println("*                     DONATION CONFIRMATION                     *"); 
                        System.out.println("*                                                               *");
                        System.out.println("* To:                                                           *");
                        System.out.println("*    Beneficiary: " + donation.getauthor());
                        System.out.println("*                                                               *");
                        System.out.println("* From:                                                         *");
                        System.out.println("*    Name: " + donorname);
                        System.out.println("*    Quantity of " + donation.gettype() + " to donate: " + donationamt);
                        System.out.print("*    Sending method: ");
                        if(opNum == 1){
                            System.out.println("Self sending");
                            System.out.println("*    Sending Date: " + date);
                        }
                        else{
                            System.out.println("Postage / Courier");
                            System.out.println("*    Your address: " + donoradd);
                            System.out.println("*    Postage service company: " + postagecmp);
                            System.out.println("*    Sending Date: " + date);
                        }
                        System.out.println("*                                                               *");
                        System.out.println("* Do you agree with this donation?                              *"); 
                        System.out.println("*   <1> Yes                                                     *");
                        System.out.println("*   <2> No                                                      *");
                        System.out.print("* Option: ");
                        opNum = Integer.parseInt(scanner.nextLine());
                        System.out.println("*                                                               *");
                        System.out.println("*****************************************************************");
                        System.out.println();
                        System.out.println("*****************************************************************");
                        System.out.println("*                                                               *");
                        if(opNum == 1){ 
                            System.out.println("*                     Donation sucessful.                       *");
                            System.out.println("*          Thank you for your kindness and genorosity!          *");
                            System.out.println("*                                                               *");
                            System.out.println("*****************************************************************");
                        }
                        else{ 
                            System.out.println("*                     Donation declined.                        *");
                            System.out.println("*                                                               *");
                            System.out.println("*****************************************************************");
                            return;
                        } 
                    }
                    int temptarget = donation.gettarget();
                    int tempcurrent = donation.getcurrent();
                    tempcurrent += donationamt;
                    donation.setcurrent(tempcurrent);
                    if (tempcurrent >= temptarget){
                        deleteDonation(Title, 1);
                        break;
                    }
                    return;
                }
            }
            System.out.println("Donation not found, please try again.");
            return;
        }
        else{
            return;
        }

    }
    
    private int otp(){ 
        Random otp = new Random();
        return 1000 + otp.nextInt(8999);
    }

    private void DonationPost(){
        System.out.println("*****************************************************************");                          
        System.out.println("*                           ADD POST                            *");
        System.out.print("* Title: ");
        String title = scanner.nextLine();
        System.out.print("* Content: ");
        String content = scanner.nextLine();
        System.out.print("* Author: ");
        String author = scanner.nextLine();
        System.out.println("* Please choose the type of donation you are willing to accept: ");
        System.out.println("*   <1> Monetary Donation                                       *");
        System.out.println("*   <2> Non-Monetary Donation                                   *");
        System.out.print("* Please enter Your Option: ");
        opNum = Integer.parseInt(scanner.nextLine());
        String type;
        int current = 0;
        int target = 0;
        if (opNum == 1){
            type = "Money";
            System.out.print("  Donation target: $"); 
            target = Integer.parseInt(scanner.nextLine());
            donations.add(new DonationAL(title, content, author, type, current, target, null, null));
        }
        else if (opNum == 2){
            System.out.println("Please choose the type you want to donate.");
            System.out.println(" <1> Clothing");
            System.out.println(" <2> Books");
            System.out.println(" <3> Food");
            System.out.println(" <4> Other");
            System.out.print("* Please enter Your Option: ");
            opNum = Integer.parseInt(scanner.nextLine());
            switch (opNum) {
                case 1:
                    type = "Clothing";
                    System.out.print("  Donation target (quantity): "); 
                    target = Integer.parseInt(scanner.nextLine());
                    donations.add(new DonationAL(title, content, author, type, current, target, null, null));
                    break;
                case 2:
                    type = "Books";
                    System.out.print("  Donation target (quantity): "); 
                    target = Integer.parseInt(scanner.nextLine());
                    donations.add(new DonationAL(title, content, author, type, current, target, null, null));
                    break;
                case 3:
                    type = "Food";
                    System.out.print("  Donation target (quantity): "); 
                    target = Integer.parseInt(scanner.nextLine());
                    donations.add(new DonationAL(title, content, author, type, current, target, null, null));
                    break;
                case 4:
                    System.out.print("* Enter the type of goods: ");
                    type = scanner.nextLine();
                    System.out.print("  Donation target (quantity): "); 
                    target = Integer.parseInt(scanner.nextLine());
                    donations.add(new DonationAL(title, content, author, type, current, target, null, null));
                    break;
                default:
                    break;
            }
        }
        else{
            System.out.println("Invalid option");
            return;
        }
        System.out.println("Post added successfully.");
        System.out.println("*                                                               *");
        System.out.println("*****************************************************************");
    }

    private void editDonation(){
        viewDonation(norole);
        System.out.println("*****************************************************************");
        System.out.println("*                        EDIT DONATION                          *");
        System.out.print("* Enter the title of the donation to edit: ");
        String titleInp = scanner.nextLine(); 
        for (DonationAL donation : donations) {
            if (donation.gettitle().equals(titleInp)){
                System.out.println("* Please enter the part you want to edit:                       *");
                System.out.println("*    <1> Content                                                *");
                System.out.println("*    <2> Author                                                 *");
                System.out.print("* Option: ");
                int part = Integer.parseInt(scanner.nextLine()); 
                switch(part){
                    case 1:
                        System.out.print("* Enter new content: ");
                        String newCon = scanner.nextLine(); 
                        donation.setcontent(newCon);
                        System.out.println("* Donation updated successfully.");
                        System.out.println("*                                                               *");
                        System.out.println("*****************************************************************");
                        break;
                    case 2:
                        System.out.print("Enter new Author: ");
                        String newAut = scanner.nextLine(); 
                        donation.setauthor(newAut);
                        System.out.println("Donation updated successfully.");
                        System.out.println("*                                                               *");
                        System.out.println("*****************************************************************");
                        break;
                    default:
                        System.out.println("Invalid option!");
                        System.out.println("*                                                               *");
                        System.out.println("*****************************************************************");
                }
                return; 
            }
        }
        System.out.println("* Donation not found.");
        System.out.println("*                                                               *");
        System.out.println("*****************************************************************");
    }

    private void adminDeleteDonation(){
        viewDonation(norole);
        System.out.println();
        System.out.print("Enter the title of the donation to delete: ");
        String titleInp = scanner.nextLine(); 
        deleteDonation(titleInp, 2);
    }

    private void deleteDonation(String titleInp, int caller){ 
        for (DonationAL donation : donations) {
            if (donation.gettitle().equals(titleInp)){
            System.out.println("*****************************************************************");
            System.out.println("*                        DELETE DONATION                        *");
            System.out.println("*                                                               *");
            System.out.println("*                 Donation removed successfully.                *");
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");
            System.out.println();
            if(caller == 1){
                System.out.println("*****************************************************************");
                System.out.println("*                    HIT TARGET ANNOUNCEMENT                    *");
                System.out.println("*                                                               *");
                System.out.println("*          This donation post has reached its target!           *");
                System.out.println("*            Thanks for all the support and love! <3            *");
                System.out.println("*                                                               *");
                System.out.println("*****************************************************************");
            } 
            donations.remove(donation);
            return;
            }
        }
        System.out.println("Donation not found.");
        System.out.println("*                                                               *");
        System.out.println("*****************************************************************");
    }

    private void shareDonation(){
        viewDonation(norole);
        System.out.println("*****************************************************************");
        System.out.println("*                       SHARE DONATION                          *");
        
        if (donations.isEmpty()) {
            System.out.println("* No posts to share.");
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");
            return;
        }

        System.out.print("* Enter your username: ");
        String SharedByusername = scanner.nextLine();
        User SharedByUser = findUserByUsername(SharedByusername);
        if(SharedByUser == null){
            System.out.println("* User not found.");
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");
            return;
        }
        
        System.out.print("* Enter the recipient's username: ");
        String SharedTousername = scanner.nextLine();
        User SharedToUser = findUserByUsername(SharedTousername);
        if(SharedToUser == null){
            System.out.println("* User not found.");
            System.out.println("*                                                               *");
            System.out.println("*****************************************************************");
            return;
        }

        System.out.print("* Enter the title of the donation to share: ");
        String titleInp = scanner.nextLine(); 
        for (DonationAL donation : donations) {
            if (donation.gettitle().equals(titleInp)){
                System.out.println("*  Sharing Donation...");
                System.out.println("*                                                               *");
                System.out.println("*                                                               *");
                System.out.println("* Shared To: " + SharedTousername);
                System.out.println("* Shared By: " + SharedByusername);
                System.out.println();
                System.out.println(donation);
                System.out.println("*                                                               *");
                System.out.println("*                 Donation shared successfully.                 *");
                System.out.println("*                                                               *");
                System.out.println("*****************************************************************");
                shareddonations.add(new DonationAL(donation.gettitle(), donation.getcontent(), donation.getauthor(),
                                                   donation.gettype(), donation.getcurrent(), donation.gettarget(), 
                                                   SharedToUser.getUsername(), SharedByUser.getUsername()));
                return;
            }
        }
        System.out.println("Donation not found.");
        System.out.println("*                                                               *");
        System.out.println("*****************************************************************");
    }

    private void viewSharedDonation(){
        if (shareddonations.isEmpty()){
            System.out.println("No shared donations available");
            return;
        }

        System.out.print("* Enter your username: ");
        String username = scanner.nextLine();
        User User = findUserByUsername(username);
        if(User == null){
            System.out.println("* User not found.");
            return;
        }

        boolean AnySharedPostByUser = false;
        System.out.println("*****************************************************************");
        System.out.println("*                    DONATIONS SHARED BY YOU                    *");
        for(DonationAL shareddonation : shareddonations){
            if(shareddonation.getsharedby().equals(username)){
                System.out.println("*                                                               *");
                System.out.println(shareddonation);
                System.out.println("*                                                               *");
                AnySharedPostByUser = true;
            }
        }
        if(!AnySharedPostByUser){
            System.out.println("*                                                               *");
            System.out.println("*                       NO POST AVAILABLE                       *");
            System.out.println("*                                                               *");
        }
        System.out.println("*****************************************************************");
        System.out.println();
        
        boolean AnySharedPostToUser = false;
        System.out.println("*****************************************************************");
        System.out.println("*                    DONATIONS SHARED TO YOU                    *");
        for(DonationAL shareddonation : shareddonations) {
            if(shareddonation.getsharedto().equals(username)){
                System.out.println("*                                                               *");
                System.out.println(shareddonation);
                System.out.println("*                                                               *");
                AnySharedPostToUser = true;
            }
        }
        if(!AnySharedPostToUser){
            System.out.println("*                                                               *");
            System.out.println("*                       NO POST AVAILABLE                       *");
            System.out.println("*                                                               *");
        }
        System.out.println("*                                                               *");
        System.out.println("*****************************************************************");
    }

    private ArrayList<User> users = new ArrayList<>();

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