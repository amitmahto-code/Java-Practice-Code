// Create a class Student with:
// - Instance variable: name
// - Static variable: collegeName
// - Static block: Initialize collegeName = "SDJ College".
// - Static method: displayCollege()
// - Instance method: displayStudent()
// Create three Student objects and demonstrate that all students share the same collegeName.

class Student  {
    String naam;
    static String collageName;

    static {
        collageName = "SDJ collage";
    }

    static public void displayCollege(){
        System.out.println("Collage Name : "+collageName);
    }
    public void displayStudent(){
        System.out.println("Student : "+naam);
    }
    
}

public class StaticMethod {
    public static void main(String[] args) {
        Student[] s = new Student[3];
        s[0] = new Student();
        s[0].naam = "Amit";

        s[1] = new Student();
        s[1].naam = "Kunal";

        s[2] = new Student();
        s[2].naam = "Kartik";

        for(int  i =0 ;i<s.length;i++){
            s[i].displayStudent();
            Student.displayCollege();

        }



    }
}
