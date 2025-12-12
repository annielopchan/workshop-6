
/**
 * Write a description of class ques7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ques7
{
    public static void main(String[] args) {
        // 2x3 array
        String[][] seats = new String[2][3];

        seats[0][0] = "Giselle";
        seats[0][1] = "Mark";
        seats[0][2] = "Johnny";
        
        //null values
        seats[1][0] = "";
        seats[1][1] = "";
        seats[1][2] = "";
        
        System.out.println("Movie seating");
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == null || seats[i][j].isEmpty()) {
                    System.out.print("[empty] ");
                } else {
                    System.out.print("[" + seats[i][j] + "] ");
                }
            }
            System.out.println(); 
        }
    }
}
