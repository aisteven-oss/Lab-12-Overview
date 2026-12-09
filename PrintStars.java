/**
 * Provides methods to print a number of stars.
 */
public class PrintStars {

    
    /**
     * Prints 5 stars
     */
    /**
 * the number of stars.
 *
 * @param Numberofstars the specified number of stars
 */



    public void printStars(int NumberofStars) {
        for (int i = 1; i < NumberofStars; i+) {
            System.out.print("*");
        }
        System.out.println();
    }
    
    public void print5Stars() {
        for (int i = 1; i < 5;) {
            System.out.print("*");
            i = i+1;
        }
        System.out.println();
    }


    public static void main(String[] args) {
        PrintStars runner = new PrintStars();
        runner.printStars(7);
    }
}
