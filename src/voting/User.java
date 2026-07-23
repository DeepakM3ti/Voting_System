package voting;

public class User {

    private String voterId;
    private String name;
    private String fatherName;
    private String mobile;
    private String aadhaar;
    private int age;
    private String password;

    public User(String voterId, String name, String fatherName,
                String mobile, String aadhaar, int age, String password) {

        this.voterId = voterId;
        this.name = name;
        this.setFatherName(fatherName);
        this.mobile = mobile;
        this.aadhaar = aadhaar;
        this.age = age;
        this.password = password;
        
    }

    public String getVoterId() {
        return voterId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    public String getPassword() {
        return password;
    }
    public String getMobile() {
        return mobile;
    }

    public String getAadhaar() {
        return aadhaar;
    }

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}
}