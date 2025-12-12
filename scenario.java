
/**
 * Write a description of class scenario here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class scenario
{
    public static void main(String[] args) {
        String[] categories = {"Fiction", "Nepali"};
        
        String[][] titles = new String[2][1];
        double[][] prices = new double[2][1];
        
        titles[0][0] = "Asahamati - 5";
        prices[0][0] = 750.0;
        
        titles[1][0] = "Palpasa - 3";
        prices[1][0] = 650.0;
        for (int i = 0; i < categories.length; i++) {
            System.out.println("Category: " + categories[i]);

            // Loop through titles in the category
            for (int j = 0; j < titles[i].length; j++) {
                if (titles[i][j] != null) {
                    System.out.println("Title: " + titles[i][j] + ", Price: " + String.format("%.2f", prices[i][j]));
                }
            }

            System.out.println(); 
        }
    }
}