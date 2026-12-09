/*
Que se genere una solución que permita presenta lo siguiente, con una sola cadena
acumuladora

1
2
3
4
5
6
7
8
9
10

Y presente la suma
 */
package ejemplos02;

/**
 *
 * @author reroes
 */
public class Ejemplo01 {

    public static void main(String[] args) {
        int contador = 1;
        int suma = 0;
        String informe = ""; 
        
        do {
            informe = String.format("%s%d\n", informe, contador);
           // suma = suma + contador;
            contador = contador + 1;
        } while (contador <= 10); 
        informe = String.format("%sLa suma es: %d\n", informe, suma);
        System.out.printf("%s\n", informe);
        
    }

}
/*
1) La diferencia es: si pongo la linea 31 me aseguro de guardar
todo lo que ya tiene informe, pero no se esta sumando nada.

2) Si escribo la 32 estoy sumando los valores que se van almacenando en el contador
en la linea 31, sin estos valores, la suma seria 0.     
*/