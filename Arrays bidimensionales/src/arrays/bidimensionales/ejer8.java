/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrays.bidimensionales;

import java.util.Scanner;

/**
 *
 * @author javi
 */
public class ejer8 {
    public static void main(String[] args) {
        Scanner teclado;
        teclado = new Scanner(System.in);
        
        int[][] tablero;
        tablero = new int[8][8];
        
        System.out.print("Dime la columna del alfil(a-h): ");
        String colum = teclado.next();
        int col = 0;
        switch(colum){
            case "a":
            col = 0;
            case "b":
            col = 1;
            case "c":
            col = 2;
            case "d":
            col = 3;
            case "e":
            col = 4;
            case "f":
            col = 5;
            case "g":
            col = 6;
            case "h":
            col = 7;
        }
        
        System.out.print("Dime la fila del alfil(0-7): ");
        int fil = teclado.nextInt();
        
        tablero[fil][col] = 1;
        
        int f = fil;
        int c = col;
        
        //Arriba Derecha
        
        f = fil;
        c = col;
        
        while(f >= 0 && f < 8 && c >= 0 && c < 8){
            tablero[f][c] = 1;
            f--;
            c++;
        }
        
        // Arriba izquierda
        
        f = fil;
        c = col;
        
        while(f >= 0 && f < 8 && c >= 0 && c < 8){
            tablero[f][c] = 1;
            f--;
            c--;
        }
        
        // Abajo Derecha
        
        f = fil;
        c = col;
        
        while(f >= 0 && f < 8 && c >= 0 && c < 8){
            tablero[f][c] = 1;
            f++;
            c++;
        }
        
        // Abajo Izquierda
        
        f = fil;
        c = col;
        
        while(f >= 0 && f < 8 && c >= 0 && c < 8){
            tablero[f][c] = 1;
            f++;
            c--;
        }
        
        System.out.print("El alfil se puede mover a las siguientes posiciones:");
        
        for (int fila = 0; fila < 8; fila++) {
            for (int columna = 0; columna < 8; columna++) {
                if(tablero[fila][columna] == 1){
                    String co = "";
                    switch(columna){
                        case 1:
                            co = "a";
                            break;
                        case 2:
                            co = "b";
                            break;
                        case 3:
                            co = "c";
                            break;
                        case 4:
                            co = "d";
                            break;
                        case 5:
                            co = "e";
                            break;
                        case 6:
                            co = "f";
                            break;
                        case 7:
                            co = "g";
                            break;
                        case 8:
                            co = "h";
                            break;
                    }
                    System.out.println("Fila " + fila + " Columna " + co);
                }
            }
        }
        
    }
}

