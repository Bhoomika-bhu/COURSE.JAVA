
class A{
    public void show1(){
        System.out.println("in A");
    }
}

class B extends A{
    public void show2(){
        System.out.println("in B");
}
}

public class Casting {

    public static void main(String[] args) {
        
    A obj = new B();    //---UP casting;
     obj.show1();
    

    B obj1= (B) obj;     //--Down casting;
     obj1.show2();     

}
    
}
