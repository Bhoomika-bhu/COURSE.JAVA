enum Day{
    mon(1),tues(2),wed(3),thur(4),fri(5),sat(6),sun(7);

private int num;

private  Day(int num) {
    this.num = num;
}

public int getNum() {
    return num;                /* we use get and set method for calling method from private 
                                      */
}

public void setNum(int num) {
    this.num = num;
}

}




public class EnumDemo {
    public static void main(String[] args) {
        
       // Day d= Day.mon; // to print specific values of enum ;
        Day[] dd= Day.values();       //to print all values in the enum
        
        
        for(Day d : dd ){          //enhanced for loop;
        
        System.out.println(d + ":" +d.getNum());  // getNum is used  to print num
        }

    }
    
}
