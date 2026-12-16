public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Invalid course size");
        }
        if (courseName == null || courseName.trim().isEmpty() || instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid course information");

        }
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        //Check if the index is valid
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        if (s == null) {
            throw new IllegalArgumentException("Invalid student");
        }
        students[index] = s;

    }
    //Calculate average GPA
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;

            }
        }
        if (count == 0) {
            return 0.0;

        }
        return sum / count;
    }
    //Find student with the most credits
    public Student highestCreditStudent(){
        Student highest = null;

        for (Student s : students){
            if (s != null){
                if (highest == null || s.getCredits() > highest.getCredits()){
                    highest = s;

                }
            }
        }
        return highest;

    }
    @Override
    public String toString(){
        int count = 0;

        for (Student s : students){
            if (s != null){
                count++;
            }
        }
        return "Course: " + courseName
                + ", Instructor: " + instructor
                + ", Students: " + count;

    }
}