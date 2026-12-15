package arrays.bidimensionales;
import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author javi
 */
public class adicional1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    Random r = new Random();
    
    int m = 0;
    double ventas[][] = new double[5][7];
    
    
    //pido datos
    for(int fila = 0;fila < 4;fila++){
    for(int columna = 0; columna < 6;columna++){
        /*System.out.println("Introduce los datos");
        ventas[fila][columna] = s.nextInt();*/
        ventas[fila][columna] = r.nextInt(0,1000);
        }
    }
    //suma por seccion(fila)
    for(int fila = 0;fila < 5;fila++){
        for(int columna = 0;columna < 6;columna++){
        ventas[4][columna] += ventas[fila][columna];
            }
    }
    
    //suma por mes(columna)
    for(int fila = 0;fila < 4;fila++){
        for(int columna = 0;columna < 7;columna++){
        ventas[fila][6] += ventas[fila][columna];
            }
    }
    
    //muestro ventas
    for(int fila = 0;fila < 5;fila++){
        System.out.println("");
    for(int columna = 0; columna < 7;columna++){
        System.out.print(ventas[fila][columna] + "\t");
        }
    }
    
    //Calcula y muestra la seccion con mayor venta total
    for(int fila = 0;fila < 5;fila++){
        for(int columna = 0;columna < 6;columna++){
            if(ventas[4][columna] > ventas[4][columna])
                m = (int) ventas[4][columna];
            }
    }
    if(m > 0){
        System.out.println(m);
    }
    
    }
}
