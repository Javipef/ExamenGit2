package arrays.bidimensionales;
import java.util.Scanner;
/**
 *
 * @author javi
 */
public class ejer2 {
    public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
  
    int t[][] = new int[5][6];
    int c[] = new int[5];
    int sumt = 0;
        for (int i = 0; i < 4; i++) {
            for(int j = 0;j < 5;j++){
                System.out.println("Introduzca su numero: ");
                t[i][j] = s.nextInt();
            }
        }
        for(int i = 0;i < 4;i++){
            int sum = 0;
            for(int j = 0;j < 5;j++){
                System.out.print(t[i][j] + "\t");
                sum = sum + t[i][j];
                c[j] = c[j] + t[i][j];
            }
            System.out.println("| " + sum);
            sumt = sumt + sum;
        }
        for(int i = 0; i < 5;i++){
            System.out.print("---------");
        }
        System.out.println();
        
        for(int j = 0; j < 5;j++){
            System.out.print(c[j] + "\t");
        }
        
        System.out.println(" |" + sumt);
}
}