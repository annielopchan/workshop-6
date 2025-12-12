import java.util.Scanner;

/**
 * Write a description of class ques5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ques5
{
public static void main (String[] args){
    String[] district ={"Morang","Kathmandu","Kaski", "Sindhuli" };
    System.out.println("District List:");
    for (int i = 0; i < district.length; i++) {
            System.out.println((i + 1) + ". " + district[i]);
         }
    Scanner sc = new Scanner(System.in);
    System.out.print("\nEnter the number of districts: ");
    int n = sc.nextInt();
    sc.nextLine();
    String[] dynamicDistricts = new String[n];
    for (int i = 0; i < n;i++) {
            System.out.print("Enter district name " + (i + 1) + ": ");
            dynamicDistricts[i] = sc.nextLine();
         }
        System.out.println("\nUpdated District List:");
    for (int i = 0; i < dynamicDistricts.length; i++) {
            System.out.println((i + 1) + ". " + dynamicDistricts[i]);
    }
 }
}