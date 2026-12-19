// Create an Employee class with:
// - name
// - id
// - salary
// Create 3 Employee objects and:
// 1. Accept details from the user.
// 2. Display all employees.
// 3. Find and display the employee with the highest salary

import java.util.Scanner;


class Empdetails {
    
    private String name;
    private int id;
    private int salary;
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    
    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }
    
    
}

public class Employee {
    
    public static void main(String[] args) {
        
        String name;
        int id;
        int salary;

        Scanner sc = new Scanner(System.in);
        Empdetails[] emp = new Empdetails[3];

        // Taking input from user 
        for(int i =0;i<emp.length;i++){
            emp[i] = new Empdetails();
            System.out.println("Enter Employee name : ");
            name = sc.next();
            System.out.println("Enter Employee ID : ");
            id = sc.nextInt();
            System.out.println("Enter Employee Salary : ");
            salary = sc.nextInt();
            emp[i].setName(name);
            emp[i].setId(id);
            emp[i].setSalary(salary);
        }
        int temp = 0;
        int index=0;
        // Display all employee
        for(int i =0 ;i<emp.length;i++){
            
            System.out.println("Employee Name : "+ (emp[i].getName()) +" "+"Id : "+(emp[i].getId())+" "+"Salary : "+ (emp[i].getSalary()));
            if(temp < emp[i].getSalary()){
                temp = emp[i].getSalary();
                index = i;
            }
            
            
        }
        System.out.println("Highest salary employee ");
        System.out.println("Employee Name : "+ (emp[index].getName()) +" "+"Id : "+(emp[index].getId())+" "+"Salary : "+ (emp[index].getSalary()));

        sc.close();


    }
    
}
