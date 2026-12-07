import java.util.Scanner;

class A extends Thread{
   public void run(){
    for(int i=1; i<10;i++){     //     Scanner sc= new Scanner(System.in);
    System.out.println("hi");         // int n= sc.nextInt();5
 
    try{
    Thread.sleep(5);
  }
  catch(InterruptedException e){e.printStackTrace();
  }

}
}
}
class B extends Thread{
    public void run(){
   
        for(int i=1; i<10;i++){                      //     Scanner sc= new Scanner(System.in);
        System.out.println("hello");            // int n= sc.nextInt();
   
    try{
    Thread.sleep(5);
  }
  catch(InterruptedException e){e.printStackTrace();
  }
   
    }                        //try and catch method is uded to run the thread simultaneously  by using "sleep"
}
}
public class Thread1 {
   public static void main(String[] args) {
    
    A obj1 = new A();
    B obj2 = new B();
    obj1.start();
    try{
    Thread.sleep(5);
  }
  catch(InterruptedException e){
    e.printStackTrace();
  }
    
    obj2.start();
   } 
}
