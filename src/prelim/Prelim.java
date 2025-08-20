
package prelim;

import java.util.Scanner;


public class Prelim {

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Prelim score: ");
        double prelim = scanner.nextDouble();
        System.out.print("Enter Midterm score: ");
        double midterm = scanner.nextDouble();
        double average = (prelim + midterm) / 2;
        System.out.printf("Total average: %.2f\n", average);
        scanner.close();
    }
    
}
