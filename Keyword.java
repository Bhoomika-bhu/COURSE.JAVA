class A{
    public A(){
       
        System.out.println("in A");
    }
    public A(int n){
         
        System.out.println("in int A");
    }
}

class B extends A{
    public  B(){             //super keyword is for calling constructor of parent class
        //super(1);

        System.out.println("in B");
    }
    public B(int a)
    {
        //super( );
        this();         // this keyword is used to call constructor of the another class itself;
        System.out.println("in int B");
    }
}

public class Keyword{

    public static void main(String[] args) {
        B obj = new B(2);
  
    }
    
}
