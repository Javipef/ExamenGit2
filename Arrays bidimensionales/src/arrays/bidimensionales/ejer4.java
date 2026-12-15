/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrays.bidimensionales;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author javi
 */
public class ejer4 {
    public static void main(String[] args) throws InterruptedException {
    Scanner s = new Scanner(System.in);
    Random r = new Random();
    
    int t[][] = new int[5][6];
    int c[] = new int[5];
    int sumt = 0;

    for (int i = 0; i < 4; i++) {
            for(int j = 0;j < 5;j++){
                t[i][j] = r.nextInt(100,999);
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
            Thread.sleep(1000);
            sumt = sumt + sum;
        }
        for(int i = 0; i < 5;i++){
            System.out.print("---------");
        }
        System.out.println();
        
        for(int j = 0; j < 5;j++){
            System.out.print(c[j] + "\t");
        }
        Thread.sleep(1000);
        System.out.println(" |" + sumt);
}
}

