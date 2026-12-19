
// in constructor they have allready frist line is supper method that called parent class;
// with the use of THIS keyword we can call defalut and perametrazierd constructor
// in cunstructor that only one explicit method can use either THIS OR SUPPER
class a 
{
    public a(){
        super();
        System.out.println("in a");
    }

    public a(int n){
        super();
        System.out.println("in int a");
    }
}

class b extends a
{
    public  b()
    {   super();
        System.out.println("in b");
    }

    public b(int c){

        this();
        System.out.println("in int b");
    }
}

public class ThisAndSupper {
 public static void main(String[] args) {
    b b1 = new b(6);
 }   
}
