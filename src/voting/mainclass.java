package voting;

import java.util.Scanner;

public class mainclass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        VotingSystem voting = new VotingSystem();

        int choice;

        do {

            System.out.println("\n=====================================================");
            System.out.println("          YERMARUS VILLAGE");
            System.out.println("     DIGITAL SARPANCH ELECTION");
            System.out.println("---------------VOTE IS OUR RIGHT-------------------------");
            System.out.println("=============================================================");
            System.out.println("1. Village Details");
            System.out.println("2. Register");
            System.out.println("3. Vote");
            System.out.println("4. Display Result");
            System.out.println("5. Admin Login");
            System.out.println("6. Exit");
            System.out.print("Enter Your Choice : ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:

                voting.villageDetails();
                break;

            case 2:

                System.out.println("\n============== REGISTRATION =============");

                System.out.print("Enter Name : ");
                String name = sc.nextLine();

                System.out.print("Enter Father's Name : ");
                String father = sc.nextLine();

                System.out.print("Enter Mobile Number : ");
                String mobile = sc.nextLine();

                System.out.print("Enter Aadhaar Number : ");
                String aadhaar = sc.nextLine();

                System.out.println("\nEnter Date of Birth");

                System.out.print("Day : ");
                int day = sc.nextInt();

                System.out.print("Month : ");
                int month = sc.nextInt();

                System.out.print("Year : ");
                int year = sc.nextInt();

                sc.nextLine();

                voting.register(name, father, mobile, aadhaar,
                        day, month, year);

                break;

            case 3:
                System.out.println("\n========== VOTER LOGIN ==========");

                System.out.print("Enter Voter ID : ");
                String voterId = sc.nextLine();

                System.out.print("Enter Password : ");
                String password = sc.nextLine();

                if (voting.login(voterId, password)) {
                    voting.displayCandidates();
                    System.out.print("Enter Candidate Number : ");
                    int vote = sc.nextInt();
                    sc.nextLine();
                    try {
                        voting.castVote(voterId, vote);

                    } catch (AlreadyvotedException e) {
                        System.out.println(e.getMessage());
                    }
                }
                break;
            case 4:
                voting.displayResult();
                break;
            case 5:
                System.out.println("\n========== ADMIN LOGIN ==========");
                System.out.print("Username : ");
                String adminUser = sc.nextLine();
                System.out.print("Password : ");
                String adminPass = sc.nextLine();
                if (voting.adminLogin(adminUser, adminPass)) {

                    System.out.println("\nAdmin Login Successful.");

                    voting.viewAllUsers();
                } else {
                    System.out.println("Invalid Admin Username or Password.");
                }

                break;
            case 6:
                System.out.println("\n==================================================");
                System.out.println("Thank You!");
                System.out.println("Yermarus Village Digital");
                System.out.println("Sarpanch Election Closed.");
                System.out.println("=================================================================");
                break;

            default:

                System.out.println("Invalid Choice!");

            }

        } while (choice != 6);

        sc.close();
    }
}