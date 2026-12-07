class A implements Runnable{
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
class B implements Runnable{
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
}public class Thread2 {
   public static void main(String[] args) {
    
    Runnable obj1 = new A();
    Runnable obj2 = new B();

    Thread t1 = new Thread(obj1);
    Thread t2 = new Thread(obj2);
    t1.start();
//     try{
//     Thread.sleep(5);
//   }
//   catch(InterruptedException e){
//     e.printStackTrace();
//   }
    
    t2.start();
   } 
}
