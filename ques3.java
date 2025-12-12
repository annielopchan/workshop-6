import java.util.Scanner;

/**
 * Write a description of class ques3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ques3
{
    public static void main (String[] args){
      String[] student ={"Saroj","Sushant","Ujjwal","Rabina","Sandesh"};
      
      System.out.println("Student List:");
      for(int i = 0; i< student.length; i++)
       {
        System.out.println(student[i]);
       }
       
      System.out.print("\nName at index 2: " +student[2]);
      
      student[4]="Anne";
      System.out.print("\nUpdated name at index 4: " +student[4]);
      
      //scanner
      Scanner input=new Scanner(System.in);
      System.out.println("\nEnter an index to update: ");
      int index=input.nextInt();
      input.nextLine();
      System.out.println("Enter a new name: ");
      String names=input.nextLine();
      
      if (index >= 0 && index < student.length) {
            student[index] = names;
        } else {
            System.out.println("Invalid index!");
        }
        System.out.println("\nUpdated Student List:");
      for(int i=0; i<student.length; i++)
        {
            System.out.println(student[i]);
        }
    }
}