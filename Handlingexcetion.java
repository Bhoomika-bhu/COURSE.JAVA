

class BhoomException extends Exception{      /*to create our own exception we use one class that extends exception  */
    
    public BhoomException (String str){      // constructor of own exception "which is always with Strnig parameter"

   super(str);
}
}

public class Handlingexcetion {
    public static void main(String[] args) {
        
int i=2;
int j=0;
try{
    j=2/i;
    if(j!=0){
    // throw new ArithmeticException("wrong exception");

    throw new BhoomException("my exception");
}
}

catch(BhoomException e){    //this used to catch the exception;
    j=2/1;
    System.out.println("somthing went wrong"  + e);
}
catch(Exception e){
    System.out.println("divide by zero error");  // e is used specify which type of exception 
}
   System.out.println(j);



    }

    
}
