/*
 * Program.java            1.0 10/11/2025
 * 
 * Reads for the even numbers that apears and sums them
 * 
 * Copyright 2025 Chriz Davey Lubera Palacpac
 * 
 * This is free software. license under GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.
 */
package average;
import java.util.Scanner; 

 public class ProgramTUI {    
    /**
     * 
     * @param args not used.
     */
    public static void main (String[] args) {
        int number, maxim, minim;
        ProgramTUI p = new ProgramTUI();
        Scanner s = new Scanner(System.in);
        System.out.printf("Donam numeros qualsevol donam 0 si vols parar\n");
		number = s.nextInt();
        maxim = number;
        minim = number;
        while (number != 0) {
			if (number > maxim ) {
				maxim = number;
			} else if (number < minim){
				minim = number;
			}
			System.out.printf("Donam uns numeros aleatoris\n");
			number = s.nextInt();
		}
		System.out.printf("\nMaximum nombre %d \n", maxim  );
		System.out.printf("Minim nombre %d \n", minim  );
    }
}

