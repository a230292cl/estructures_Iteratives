/*
 * Program.java            1.0 3/11/2025
 * 
 * Looking for the Ascii with ascending numbers with for loop
 * 
 * Copyright 2025 Chriz Davey Lubera Palacpac
 * 
 * This is free software. license under GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.
 */
package ascii;
import java.util.Scanner; 

 public class Program {
     /**
     * Calculate what is the character of the enumarated number
     * 
     * @param N1 is a integer number
     * @param N2 is a integer number
     */
    public void writeASCII(int n1, int n2) { 
        int i;
        for (i = n1; i <= n2; i++) {
			System.out.printf("%d:  %c \n", i,(char)i);
        }
    }
    
    /**
     * 
     * @param args not used.
     */
    public static void main (String[] args) {
        Program p = new Program();
        p.writeASCII(1,157);
    }
}
