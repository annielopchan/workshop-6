
/**
 * Write a description of class ques6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ques6
{
    public static void main (String[] args){
     int[][] marks = new int[2][2];
     
     marks[0][0] = 80;  // Student 1 
     marks[0][1] = 75;  // Student 1
     marks[1][0] = 90;  // Student 2
     marks[1][1] = 85;  // Student 2
     
     System.out.println("Marks Table:");
     System.out.println("Student\tNepali\tEnglish");
     for (int i = 0; i < 2; i++) {
            System.out.print("S" + (i + 1) + "\t");
            for (int j = 0; j < 2; j++) {
                System.out.print(marks[i][j] + "\t");
            }
            System.out.println();
        }
     for (int i = 0; i < 2; i++) {
            int total = 0;
            for (int j = 0; j < 2; j++) {
                total += marks[i][j];
            }
            System.out.println("Total marks of Student " + (i + 1) + ": " + total);
        }
    }
}