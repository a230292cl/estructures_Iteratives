/*
 * Program.java            1.0 29/10/2025
 * 
 * Looking for the descending numbers with While loop
 * 
 * Copyright 2025 Chriz Davey Lubera Palacpac
 * 
 * This is free software. license under GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.
 */
package evenNumbers;
import java.util.Scanner; 

 public class Program1 {
     /**
     * Calculate what is the minimum between 2 numbers
     * 
     * @param N1 is a integer number
     * @param N2 is a integer number
     */
    public void writeAscNumbers(int n1, int n2) { 
        int i;
        i = n2;
       while (i >= n1) {
        	System.out.print(i + " ");
        	i--;
        }
        System.out.println();
    }
    
    /**
     * 
     * @param args not used.
     */
    public static void main (String[] args) {
        Program1 p = new Program1();
        p.writeAscNumbers(1,12);
    }
}
