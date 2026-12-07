

public class Students{
    public static void main(String[] args) {
        
        Student s1=new Student();   //array object
        s1.name="Bhoo";
        s1.marks=100;
        
        Student s2=new Student();
        s2.name="Bho";
        s2.marks=90;

        Student s3=new Student();
        s3.name="Bo";
        s3.marks=80;

        Student students[]=new Student[3];
       
         students[0]=s1;
          students[1]=s2;
           students[2]=s3;

    for (int i=0; i<students.length; i++){
           System.out.println(students[i].name + ":" + students[i].marks);
    }






    }
}
  