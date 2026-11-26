import java.util.Scanner;
/**
 * Ejercicio 01: "Serie numérica 1: Realizar un programa Java que permita 
 * presentar en pantalla la siguiente secuencia: 	
 *      1/10
	2/11
	3/12
	4/13
	5/14
	6/15"
 * @author Felipe
 * @version 1.0
 */
public class Ejercicio02_SerieNumerica {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in); 
        int contCiclo = 1, numerador = 1, denominador = 10;
        do{
            System.out.println(numerador + "/"+ denominador);
            numerador ++;
            denominador ++;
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