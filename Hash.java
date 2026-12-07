class A{
    String name;
     int price;


     @Override
     public String toString() {
        return "A [name=" + name + ", price=" + price + "]";
     }


     @Override
     public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + price;
        return result;
     }


     @Override                                 
     public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        A other = (A) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (price != other.price)
            return false;
        return true;
     }
     /*steps to create this by ide
    1.right click
   2.source authantication
 3.for creating ro string--tostring
    4. to equal and hashcode also thr */


}


public class Hash {
    public static void main(String[] args) {
        
  

    A obj = new A();
    obj. name="car";
    obj.price=1000;

    A obj1 = new A();
    obj1. name="car";
    obj1.price=1000;

    System.out.println(obj.name + ":" +obj.price );
   
}
  }