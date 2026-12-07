interface A{
    void show();    //no need to mention public;
    void config();
}

interface X{
   void run();
}


class B implements A , X{
    public void show(){
        System.out.println("in show");
    }

    public void config(){
        System.out.println("in config");
    }
    public void run(){
        System.out.println("in another interface method--run");
    }
}


public class inter {
    public static void main(String[] args) {
        
   

      A obj = new B();  //refering parent class and creating subclass object;
      obj.show();              // B  obj = new B();              
      obj.config();          // obj.config();
      X obj1= new B();   // obj.show(); 
      obj1.run();             // obj.run();                
}
}