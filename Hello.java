class Music
{
    
public void playmusic(){
    System.out.println("music is playing");
   }
public int penprice(int a)
{
    if(a>10)
      return 5;
    else
        return 4;
}
}
public class Hello
{
    public static void main(String a[])
     {
        Music m1=new Music();
     m1.playmusic();
     
   int i= m1.penprice(10);
   System.out.println(i);
   
    
}
}