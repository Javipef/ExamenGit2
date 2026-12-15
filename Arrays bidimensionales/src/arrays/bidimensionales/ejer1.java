
package arrays.bidimensionales;

import java.util.Scanner;

public class ejer1 {
    public static void main(String[] args) {
        int[][] num = new int[3][6];
        num[0][1]=30;
        num[0][2]=2;
        num[0][5]=5;
        num[1][0]=75;
        num[2][2]=-2;
        num[2][3]=9;
        num[2][5]=11;
        
        for (int i = 0; i < 3; i++) {
            System.out.print("Fila: " + i);
            for (int j = 0; j < 6; j++) {
                System.out.printf("%10d ", num[i][j]);
            }
            System.out.println("");
        }
    }
}
