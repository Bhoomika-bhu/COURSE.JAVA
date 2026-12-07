class Student
{
  String name;
  int rollno;
  int marks;
}
    public class Array1
    {
      public static void main(String a[])
       {
      Student s1 = new Student();
      s1.name="hi";
      s1.rollno=01;
      s1.marks=90;

      Student s2 = new Student();
      s2.name="ki";
      s2.rollno=02;
      s2.marks=92;

      Student s3 = new Student();
      s3.name="bi";
      s3.rollno=03;
      s3.marks=98;

      Student students[] = new Student[3];
      students[0] =s1;
      students[1] =s2;
      students[2] =s3;

      for(int i=0;i<students.length;i++)
      {
        System.out.print(students[i].name+":"+students[i].rollno+":"+students[i].marks);
        System.out.println();
      }
    }
 }