import java.util.Scanner;
/**
 * Ejercicio 01: "Serie numérica 2: Realizar un programa Java que permita
 * presentar en pantalla la siguiente secuencia:
 *      5/10
	10/12
	15/14
	20/16
	25/18
	30/20
 * @author Felipe
 * @version 1.0
 */
public class Ejercicio03_SerieNumerica2 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in); 
        int contCiclo = 1, numerador = 5, denominador = 10;
        do{
            System.out.println(numerador + "/"+ denominador);
            numerador +=5 ;
            denominador +=2;
            contCiclo ++;
        }while (contCiclo <= 6);
}
}
/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 * run:
5/10
10/12
15/14
20/16
25/18
30/20
BUILD SUCCESSFUL (total time: 0 seconds)

 */