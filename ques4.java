import java.util.Scanner;

/**
 * Write a description of class ques4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ques4
{
    public static void main (String[] args){
       int[] score = new int[5];
       int sum = 0;
       
       //initializing scores
       score[0]= 10;
       score[1]= 20;
       score[2]= 30;
       score[3]= 40;
       score[4]= 50;
       
      for (int i = 0; i < score.length; i++) {
            System.out.println(score[i]);
            sum += score[i];
      }
      System.out.println("The sum of all scores is : "+sum);
      double avg = (double) sum / score.length;
      System.out.println("The average of all scores is : "+avg);
      
      
      int highest=score[0];
      int lowest=score[0];
       for(int i=0;i<score.length;i++)
        {
            if(score[i]>highest)
            {
                highest=score[i];
            }
            if(score[i]<lowest)
            {
                lowest=score[i];
            }
      }
      System.out.println("Highest score among all is :" +highest);
      System.out.println("Lowest score among all is: "+lowest);
      
      Scanner input = new Scanner(System.in);
      System.out.print("Enter an index to update : ");
      int index = input.nextInt();
      input.nextLine(); 
      System.out.print("Enter new score: ");
      int newScore = input.nextInt();

      if (index >= 0 && index < score.length) {
            score[index] = newScore;
        } else {
            System.out.println("Invalid index!");
        }
        //updated array
      System.out.println("Updated Scores:");
      for (int i = 0; i < score.length; i++) {
            System.out.println(score[i]);
        }
    }
}

        
    
