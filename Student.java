// Create a class named Student.

// Requirements:
// - Create variables: name, age, and marks.
// - Create a method displayDetails() to print student information.
// - Create two objects with different student details.
// - Call the method using both objects.

class StudentDetails {
    String naam;
    int age;
    float marks;

    public  void getInput(String name,int no,float mark){
        naam = name;
        age = no;
        marks = mark;
    }

    public void displayDetails(){
        System.out.println("Student Name : "+naam+" Age : "+" makrs: "+marks);
    }

    
}

public class Student {
    public static void main(String[] args) {
        StudentDetails[] s = new StudentDetails[3];
        s[0]=new StudentDetails();
        s[1]=new StudentDetails();
        s[2]=new StudentDetails();
        s[0].getInput("Amit", 18, 79);
        s[1].getInput("Rahul", 20, 75);

        s[0].displayDetails();
        s[1].displayDetails();
        System.out.println(s[2].naam); 
    }
}
