
public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;


    // Initialize student information
    public Student(String name, String id, String major){
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        if (name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Invalid name");

        }
        this.name = name;
    }
    public String getId(){
        return id;
    }
    public void setId(String id){
        if (id == null|| id.trim().isEmpty()){
            throw new IllegalArgumentException("Invalid ID");
        }
        this.id = id;

    }
    public String getMajor(){
        return major;
    }
    public void setMajor(String major){
        if (major == null || major.trim().isEmpty()){
            throw new IllegalArgumentException("Invalid major");
        }
        this.major = major;
    }
    public double getGpa(){
        return gpa;

    }
    public void setGpa(double gpa){
        //GPA must be between 0 and 4
        if (!(gpa >= 0.0 && gpa <= 4.0)){
            throw new IllegalArgumentException("Invalid GPA");
        }
        this.gpa = gpa;
    }
    public int getCredits(){
        return credits;

    }
    public void setCredits(int credits){
        if (credits < 0){
            throw new IllegalArgumentException("Invalid credits");

        }
        this.credits = credits;

    }
    public void addCredits(int c){
        if (c < 0){
            throw new IllegalArgumentException("Invalid credits");
        }
        setCredits(credits + c);
    }
    public void updateGPA(double newGPA){
        setGpa(newGPA);
    }
    //Check honors status
    public boolean isHonors(){
        return gpa >= 3.5;

    }
    @Override
    public String toString(){
        return "Name: " + name
                + ", ID: " + id
                + ", Major: " + major
                +", GPA: " + gpa
                +", Credits: " + credits
                +", Honors: " + isHonors();
    }

}
