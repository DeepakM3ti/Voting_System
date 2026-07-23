package voting;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.Map;

public class VotingSystem {

    HashMap<String, User> users = new HashMap<>();
    HashMap<String, Boolean> voted = new HashMap<>();
    HashMap<String, Integer> votes = new HashMap<>();

    int totalPopulation = 5000;
    int eligibleVoters = 3500;
    int ineligibleVoters = 1500;

    private int voterCount = 1;

    public VotingSystem() {

        votes.put("BJP - Vishnu", 0);
        votes.put("Congress - Mahesh", 0);
        votes.put("Tractor Party - Hanumanthu", 0);
        votes.put("Cycle Party - Venky", 0);
        votes.put("NOTA", 0);
    }

    public void villageDetails() {

        System.out.println("\n===================================================");
        System.out.println("      YERMARUS VILLAGE");
        System.out.println("   DIGITAL SARPANCH ELECTION");
        System.out.println("======================================================");
        System.out.println("Total Population   : " + totalPopulation);
        System.out.println("Eligible Voters    : " + eligibleVoters);
        System.out.println("Ineligible Voters  : " + ineligibleVoters);
    }

 
    public boolean validateName(String name) {
        return name.matches("[A-Za-z ]+");
    }

    
    public boolean validateFatherName(String fatherName) {
        return fatherName.matches("[A-Za-z ]+");
    }

    
    public boolean validateMobile(String mobile) {
        return mobile.matches("[6-9][0-9]{9}");
    }

    
    public boolean validateAadhaar(String aadhaar) {
        return aadhaar.matches("\\d{12}");
    }
    
    public boolean isAadhaarExists(String aadhaar) {

        for (User user : users.values()) {

            if (user.getAadhaar().equals(aadhaar)) {
                return true;
            }
        }

        return false;
    }
    
    public boolean isMobileExists(String mobile) {

        for (User user : users.values()) {

            if (user.getMobile().equals(mobile)) {
                return true;
            }
        }

        return false;
    }
    
    public void totalRegisteredVoters() {

        System.out.println("Total Registered Voters : " + users.size());
    }
    
    public void totalVotesCast() {

        int count = 0;

        for (Boolean status : voted.values()) {

            if (status) {
                count++;
            }
        }

        System.out.println("Total Votes Cast : " + count);
    }
    
    public void pendingVoters() {

        int count = 0;

        for (Boolean status : voted.values()) {

            if (!status) {
                count++;
            }
        }

        System.out.println("Voters Yet To Vote : " + count);
    }
    
    
    public boolean adminLogin(String username, String password) {

        return username.equals("admin") &&
               password.equals("admin123");
    }

    public void register(String name,
            String fatherName,
            String mobile,
            String aadhaar,
            int day,
            int month,
            int year) {
    	
    	if (!validateName(name)) {
    	    System.out.println("invalid Name!");
    	    System.out.println("name should contain only alphabets.");
    	    return;
    	}

    	if (!validateFatherName(fatherName)) {
    	    System.out.println("invalid father name!");
    	    System.out.println("Fathe nname should contain only alphabets.");
    	    return;
    	}

    	if (!validateMobile(mobile)) {
    	    System.out.println("invalid moobile number!");
    	    System.out.println("mobile number must contain exactly 10 digits.");
    	    return;
    	}

    	if (!validateAadhaar(aadhaar)) {
    	    System.out.println("Invalid Aaadhaar number!");
    	    System.out.println("Aadhaar number must contain exactly 12 digits.");
    	    return;
    	}
    	
    	if (isMobileExists(mobile)) {
    	    System.out.println("Mobile nuumber is already registered.");
    	    return;
    	}

    	if (isAadhaarExists(aadhaar)) {
    	    System.out.println("Aadhaar number is already registered.");
    	    return;
    	}

    	LocalDate dob;

    	try {

    	    dob = LocalDate.of(year, month, day);

    	} catch (Exception e) {

    	    System.out.println("Invalid Date of Birth!");
    	    return;
    	}

    	// STEP 4: Future Date Validation
    	if (dob.isAfter(LocalDate.now())) {

    	    System.out.println("Date of Birth cannot be a future date.");
    	    return;
    	}

    	LocalDate today = LocalDate.now();

    	int age = Period.between(dob, today).getYears();

    	if (age < 18) {

    	    System.out.println("You are only " + age + " years old.");
    	    System.out.println("You are not eligible to vote.");
    	    return;
    	}

    	// Generate voter iD numberrr
    	String voterId = "YER2026" + String.format("%03d", voterCount++);

    	// Generate default password name and year
    	String firstFour;

    	if (name.length() >= 4) {
    	    firstFour = name.substring(0, 4);
    	} else {
    	    firstFour = name;
    	}

    	String password = firstFour + year;
    	
        // user createss
        User user = new User(voterId, name, fatherName,
                mobile, aadhaar, age, password);

        users.put(voterId, user);
        voted.put(voterId, false);

        System.out.println("\nRegistration Successful");
        System.out.println("Welcome : " + name);
        System.out.println("Age : " + age);
        System.out.println("Your Voter ID : " + voterId);
        System.out.println("Default Password : " + password);
    }

    public boolean login(String voterId, String password) {

        if (!users.containsKey(voterId)) {
            System.out.println("Invalid Voter ID.");
            return false;
        }

        User user = users.get(voterId);

        if (!user.getPassword().equals(password)) {
            System.out.println("Incorrect Password.");
            return false;
        }

        System.out.println("Login Successful");
        return true;
    }

    public void displayCandidates() {

        System.out.println("\n===================== CANDIDATES ====================================");

        System.out.println("1. BJP              - Vishnu");
        System.out.println("2. Congress         - Mahesh");
        System.out.println("3. Tractor Party    - Hanumanthu");
        System.out.println("4. Cycle Party      - Venky");
        System.out.println("5. NOTA");

        System.out.println("============================================================");
        System.out.println("Choose the candiate who gone develop the village");
    }

    
    public void castVote(String voterId, int choice)
            throws AlreadyvotedException {

        if (voted.get(voterId)) {

            throw new AlreadyvotedException(
                    "yyou have already voted.");
        }

        switch (choice) {

        case 1:
            votes.put("BJP - Vishnu",
                    votes.get("BJP - Vishnu") + 1);
            break;

        case 2:
            votes.put("Congress - Mahesh",
                    votes.get("Congress - Mahesh") + 1);
            break;

        case 3:
            votes.put("Tractor Party - Hanumanthu",
                    votes.get("Tractor Party - Hanumanthu") + 1);
            break;

        case 4:
            votes.put("Cycle Party - Venky",
                    votes.get("Cycle Party - Venky") + 1);
            break;

        case 5:
            votes.put("NOTA",
                    votes.get("NOTA") + 1);
            break;

        default:
            System.out.println("Invalid candidate.");
            return;
        }

        voted.put(voterId, true);

        System.out.println("vote Cast Successfullly.");
    }
   
    public void displayResult() {

        System.out.println("\n=========== FINAL RESULT ==============");

        int maxVotes = -1;
        String winner = "";

        for (Map.Entry<String, Integer> entry : votes.entrySet()) {

            System.out.println(entry.getKey() + " : "
                    + entry.getValue() + " Votes");

            if (entry.getValue() > maxVotes) {

                maxVotes = entry.getValue();
                winner = entry.getKey();
            }
        }

        System.out.println("----------------------------------------------");
        System.out.println("----------------------Congratulations----------------------------");
        System.out.println("Winner : " + winner);
        System.out.println("Total Votes : " + maxVotes);
    }
        
    
        public void viewAllUsers() {

            if (users.isEmpty()) {
                System.out.println("No Registered Voters.");
                return;
            }

            System.out.println("\n========== REGISTERED VOTERS ==========");

            for (User user : users.values()) {

                System.out.println("--------------------------------");
                System.out.println("Voter ID : " + user.getVoterId());
                System.out.println("Name : " + user.getName());
                System.out.println("Age : " + user.getAge());
                System.out.println("Mobile : " + user.getMobile());
                System.out.println("Aadhaar : " + user.getAadhaar());

                if (voted.get(user.getVoterId())) {
                    System.out.println("Voting Status : Voted");
                } else {
                    System.out.println("Voting Status : Not Voted");
                }
            }
        
    }

}