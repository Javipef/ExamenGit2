/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrays.bidimensionales;

import java.util.Random;

/**
 *
 * @author PC
 */
public class ejer5 {

    public static void main(String[] args) {
        Random r;
        r = new Random();

        int[][] array;
        array = new int[10][6];

        for (int columna = 0; columna < 10; columna++) {
            for (int fila = 0; fila < 6; fila++) {
                array[columna][fila] = r.nextInt(1000);
            }
        }

        int max = 0;
        int min = 1000;

        for (int columna = 0; columna < 10; columna++) {
            for (int fila = 0; fila < 6; fila++) {
                if (array[columna][fila] > max) {
                    max = array[columna][fila];
                }
                if(array[columna][fila] < min){
                    min = array[columna][fila];
                }
            }
        }
        
        for (int columna = 0; columna < 10; columna++) {
            for (int fila = 0; fila < 6; fila++) {
                if(array[columna][fila] == max){
                    System.out.println("El máximo se encuentra en la fila " + fila + " y la columna " + columna);
                }
                if(array[columna][fila] == min){
                    System.out.println("El mínimo se encuentra en la fila " + fila + " y la columna " + columna);
                }
            }
        }
        

    }
}
