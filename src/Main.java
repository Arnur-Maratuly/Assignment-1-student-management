public class Main{
    //Find the student with the highest GPA
    public static Student getTopStudent (Student[] arr){
        Student top = null;

        for (Student s : arr){
            if (s != null){
                if (top == null || s.getGpa() > top.getGpa()){
                    top = s;
                }
            }
        }
        return top;
    }
    public static int countHonors(Student[] arr){
        int count = 0;
        for(Student s : arr){
            if (s != null && s.isHonors()){
                count++;

            }
        }
        return count;
    }
    public static int totalCredits(Student[] arr){
        int total = 0;
        for (Student s : arr){
            if(s != null){
                total += s.getCredits();
            }
        }
        return total;
    }
    public static void main(String[] args){
        //Create students
        Student s1 = new Student ("Arnur", "001", "BDA");
        Student s2 = new Student ("Marat", "002", "BDA");
        Student s3 = new Student ("Kaisar", "003", "BDA");
        Student s4 = new Student ("Nurtas", "004", "CS");
        Student s5 = new Student ( "Sezim", "005", "SE");
        Student s6 = new Student ("Nikita", "006", "MT");
        Student s7 = new Student ("Aknur", "007", "CS");
        Student s8 = new Student ("Aset", "008", "CS");
        Student s9 = new Student ("Iliyas", "009", "SE");
        Student s10 = new Student ("Maksat", "010","CS");
        //Update GPA and credits
        s1.updateGPA(3.5);
        s1.addCredits(27);

        s2.updateGPA(3.1);
        s2.addCredits(27);

        s3.updateGPA(3.6);
        s3.addCredits(27);

        s4.updateGPA(3.4);
        s4.addCredits(29);

        s5.updateGPA(2.7);
        s5.addCredits(27);

        s6.updateGPA(2.8);
        s6.addCredits(25);

        s7.updateGPA(3.0);
        s7.addCredits(29);

        s8.updateGPA(3.3);
        s8.addCredits(29);

        s9.updateGPA(3.4);
        s9.addCredits(27);

        s10.updateGPA(2.5);
        s10.addCredits(29);

        Student[] students = {s1,s2,s3,s4,s5,s6,s7,s8,s9,s10};
        System.out.println("-----STUDENT INFORMATION-----");
        for (Student s : students){
            System.out.println(s.toString());

        }
        //Create a course and add students
        Course course = new Course(
                "Object-Oriented Programming",
                "Marat",
                students.length
        );
        for (int i = 0; i < students.length; i++){
            course.addStudent(students[i], i);

        }
        System.out.println("\n-----COURSE INFORMATION-----");
        System.out.println(course.toString());
        System.out.printf(
                "Average GPA: %.2f%n",
                course.courseAverageGPA()
        );
        System.out.println(
                "Highest credit student: "
                + course.highestCreditStudent()

        );
        //Display final results
        System.out.println("\n-----ARRAY PROCESSING-----");
        System.out.println(
                "Highest GPA student: " + getTopStudent(students)
        );
        System.out.println(
                "Number of honors students: " + countHonors(students)
        );
        System.out.println(
                "Total credits earned: " + totalCredits(students)
        );
    }

}