// public class strg {
//       public static void main(String a[]) {
//        // String name = " bhoo ";
//         //name =name +"k s";
       
//       //  StringBuffer name = new StringBuffer("Bhoomika");
//        name.deleteCharAt(4 );
//         System.out.println(name); 
//         name.length;




//----for Encapsulation -----

 class Demo{
     int age;
    String name;

    public Demo(){   //default constructor
      age = 18;
      name = "Bhoomi";
    }
   
    public Demo(int n, String m)  // Parameterized constructor
    {
        age=n;
        name=m;

    }


    public int getAge() {
      return age;
    }
    public void setAge(int age) {
      this.age = age;
    }
    public String getName() {
      return name;
    }
    public void setName(String name) {
      this.name = name;
    }

    
}

public class strg{
      public static void main(String[] args) {

            Demo obj = new Demo();
            Demo obj1 = new Demo(20,"SOmu");
            // obj.setAge(19);           //---to assign use method by using object.
            // obj.setName("Bhoo");
              System.out.println(obj.getAge()+":"+obj.getName()); //--to print private info use method tht returns
              System.out.println(obj1.getAge()+":"+obj1.getName());
        


      }

      
    }