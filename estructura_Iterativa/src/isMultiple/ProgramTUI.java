/*
 * Program.java            1.0 12/11/2025
 * 
 * Reads sequence and tells how and stops if there's a 0 or if there are equal numbers
 * 
 * Copyright 2025 Chriz Davey Lubera Palacpac
 * 
 * This is free software. license under GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.
 */
package isMultiple;
import java.util.Scanner; 

 public class ProgramTUI {    
    /**
     * 
     * @param args not used.
     */
    public static void main (String[] args) {
        int n1, n2;
        boolean found;
        ProgramTUI p = new ProgramTUI();
        Scanner s = new Scanner(System.in);
        System.out.printf("Llegire una sequencia de numeros i parare si acaba en 0 o si son iguals \n");
		n1 = s.nextInt();
		System.out.printf("Donam un altre nombre \n");
		n2 = s.nextInt();
		found = false;
		while ( n2 != 0 && !found) {
			if (n1 == n2){
				found = true;
			} else {
				n1 = n2;
				System.out.printf("Segueix amb la sequencia\n");
				n2 = s.nextInt();
			}
		}
		if (found == true) {
			System.out.printf("El nombres repetits son %d i %d", n1, n2);
		} else {
			System.out.printf("Tots el nombres son diferents");
		}
    }
}

