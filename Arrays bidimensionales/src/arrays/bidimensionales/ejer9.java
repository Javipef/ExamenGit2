/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrays.bidimensionales;
import java.util.Random;
/**
 *
 * @author javi
 */
public class ejer9 {
public static void main(String[] args) {
Random r = new Random();

int matriz[][] = new int [12][12];
int copia[][] = new int [12][12];
int capas = 6;
    for (int i = 0; i < 12; i++) {
        for (int j = 0; j < 12; j++) {
            matriz[i][j] = r.nextInt(0,101);   
        }
    }
    System.out.println("MATRIZ ORIGINAL");
    for (int i = 0; i < 12; i++) {
        System.out.println();
        for (int j = 0; j < 12; j++) {
            System.out.print(matriz[i][j] + "\t");
        }
    }
    
    for (int i = 0; i < 6; i++) {
        int inicio = i;
        int fin = 12 - 1 - i;
        //Borde de arriba
        for (int j = inicio; j < fin; j++) {
            copia[inicio][j+1] = matriz[inicio][j];
        }
        //Borde derecha
        for(int j = inicio; j < fin;j++){
            copia[j+1][fin] = matriz[j][fin];
        }
        //Borde de abajo
        for (int j = fin; j > inicio; j--) {
            copia[fin][j-1] = matriz[fin][j];
        }
        //Borde izquierdo
        for(int j = fin;j > inicio;j--){
            copia[j-1][inicio] = matriz[j][inicio];
        }
    }
    
    System.out.println();
    System.out.println();
    
    System.out.println("MATRIZ ROTADA");
    for (int i = 0; i < 12; i++) {
        System.out.println();
        for (int j = 0; j < 12; j++) {
            System.out.print(copia[i][j] + "\t");
        }
    }    
}
}