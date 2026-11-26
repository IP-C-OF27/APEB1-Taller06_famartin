import java.util.Scanner;
import java.util.Random;
/**
 * Ejercicio 01: "EAdivina un número: Dada la dinámica de juego computacional, 
 * programar una solución que genere un número entero aleatorio entre 1-N , y
 * solicita al usuario lo adivine; dé pistas si es que el usuario falla, 
 * advirtiendo la cantidad de intentos restantes. Si es que no logra adivinar,
 * muestre el mensaje "GAME OVER" ."
 * @author Felipe
 * @version 1.0
 */
public class Ejercicio01_AdivinaNumero {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in); 
        Random ale = new Random();
        int numAle = ale.nextInt(20);
        int numAdiv = 0, Intentos ;
        System.out.println("Ingrese cuantos intentos quiere: ");
        Intentos = tcl.nextInt();
        System.out.println("Estoy pensando en un numero entre 0 - 20 adivina :");

        while(Intentos > 0 ){
            numAdiv = tcl.nextInt();
            Intentos --;
            if (numAle == numAdiv){
                System.out.println("Bien Adivinaste!!!! ");
            break;}
            else
                if (numAle > numAdiv)
                    System.out.println("Mal el numero es mayor te quedan " + Intentos +" intentos,");
                    System.out.println("Ingresa otro numero:");
                else
                    System.out.println("Mal el numero es menor te quedan " + Intentos +" intentos");
                    System.out.println("Ingresa otro numero:");
        }
        if( numAdiv != numAle)
            System.out.println("GAME OVER");
    }
}
/*
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del java
 * run:
Ingrese cuantos intentos quiere: 
3
Estoy pensando en un numero entre 0 - 20 adivina :
20
Mal el numero es menor te quedan 2 intentos
18
Mal el numero es menor te quedan 1 intentos
17
Mal el numero es menor te quedan 0 intentos
GAME OVER
BUILD SUCCESSFUL (total time: 5 seconds)

 */