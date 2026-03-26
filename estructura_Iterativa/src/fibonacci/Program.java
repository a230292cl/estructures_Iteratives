/*
 * Program.java            1.0 29/10/2025
 * 
 * Looking for the ascending numbers
 * 
 * Copyright 2025 Chriz Davey Lubera Palacpac
 * 
 * This is free software. license under GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.
 */
package fibonacci;
import java.util.Scanner; 

 public class Program {
     /**
     * Calculate what is the minimum between 2 numbers
     * 
     * @param N1 is a integer number
     * @param N2 is a integer number
     */
    public void writeAscNumbers(int n1, int n2) { //Void no devuelve nada
        int i; // i == contador osea que va ascendiendo numeros 
        //usando bucle de while
        i = n1;
        while (i <= n2) {
            System.out.print(i + " ");
            i++;
        //Usando bucle de for
        //for (i = n1; i <= n2; i++) {
        //	System.out.print(i + " ");
        //}
        }
        System.out.println();
    }
    
    /**
     * 
     * @param args not used.
     */
    public static void main (String[] args) {
        Program p = new Program();
        p.writeAscNumbers(1,5);
    }
}
