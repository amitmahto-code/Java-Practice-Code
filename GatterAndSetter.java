/**
 * Demo
 */
class Demo {
    private String naame ;
    private int age;


    public String getNaame() {
        return naame;
    }
    public void setNaame(String naame) {
        this.naame = naame;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    

    
}

public class GatterAndSetter {
    public static void main(String[] args) {
        Demo d1 = new Demo();
        d1.setNaame("Amit");
        d1.setAge(20);
        System.out.println("Name : "+d1.getNaame()+" "+"Age : "+ d1.getAge());
        
    }
}
