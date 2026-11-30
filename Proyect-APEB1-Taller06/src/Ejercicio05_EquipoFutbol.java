import java.util.Scanner;
/*
Equipo de fútbol: Generar una solución que permita ingresar jugadores de fútbol;
por cada jugador se debe solicitar:
Nombre el jugador
Posición en el campo de juego
Edad
Estatura
El ciclo de ingreso de información deberá terminar cuando el usuario lo decida. 
Se debe imprimir el siguiente informe (usar una cadena de acumulación) :
Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87
 * @author Felipe
 */
public class Ejercicio05_Equipodefutbol {
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int indice, cantidad;
    double mediaEdad, mediaAltura, sumaAlturas = 0, sumaEdades = 0;
    double anios, altura;
    String jugador, puesto;
    do {
        System.out.print("Cuantos jugadores va a ingresar: ");
        cantidad = teclado.nextInt();
    } while (cantidad <= 0);
    teclado.nextLine();
    for (indice = 1; indice <= cantidad; indice++) {
         System.out.println("Jugador " + indice);
         do {
             System.out.print("Ingrese el nombre del jugador: ");
             jugador = teclado.nextLine();
         } while (jugador.trim().isEmpty());
         do {
             System.out.print("Ingrese la posicion del jugador: ");
             puesto = teclado.nextLine();
         } while (puesto.trim().isEmpty());
         do {
             System.out.print("Ingrese la edad del jugador: ");
             anios = teclado.nextDouble();
         } while (anios <= 0 || !Double.isFinite(anios));
         do {
             System.out.print("Ingrese la estatura del jugador: ");
             altura = teclado.nextDouble();
         } while (altura <= 0 || !Double.isFinite(altura));
         teclado.nextLine();

         sumaEdades = sumaEdades + anios;
         sumaAlturas = sumaAlturas + altura;

         System.out.println("Nombre: " + jugador);
         System.out.println("Posicion: " + puesto);
         System.out.println("Edad: " + anios);
         System.out.println("Estatura: " + altura);
   }
mediaEdad = sumaEdades / cantidad;
mediaAltura = sumaAlturas / cantidad;

System.out.printf("Promedio de edades: %.1f\n", mediaEdad);
System.out.printf("Promedio de estaturas: %.2f\n", mediaAltura);
 }
}
/**
 * EVIDENCIA DEL RUN (prueba con datos nuevos):
run:
Cuantos jugadores va a ingresar: 5
Jugador 1
Ingrese el nombre del jugador: Luis Torres
Ingrese la posicion del jugador: Arquero
Ingrese la edad del jugador: 25
Ingrese la estatura del jugador: 1.9
Nombre: Luis Torres
Posicion: Arquero
Diego Ruiz
Defensa
Edad: 25.0
Estatura: 1.9
Jugador 2
Ingrese el nombre del jugador: 23
Ingrese la posicion del jugador: Ingrese la edad del jugador: 1.82
Andres Lopez
Ingrese la estatura del jugador: Mediocentro
21
Nombre: Diego Ruiz
Posicion: Defensa
Edad: 23.0
Estatura: 1.82
Jugador 3
Ingrese el nombre del jugador: 1.78
Ingrese la posicion del jugador: Ingrese la edad del jugador: Ingrese la estatura del jugador: Pablo Vega
Delantero
28
Nombre: Andres Lopez
Posicion: Mediocentro
Edad: 21.0
1.85
Estatura: 1.78
Jugador 4
Ingrese el nombre del jugador: Mario Castro
Ingrese la posicion del jugador: Ingrese la edad del jugador: Delantero
Ingrese la estatura del jugador: 26
1.8
Nombre: Pablo Vega
Posicion: Delantero
Edad: 28.0
Estatura: 1.85
Jugador 5
Ingrese el nombre del jugador: Ingrese la posicion del jugador: Ingrese la edad del jugador: Ingrese la estatura del jugador: Nombre: Mario Castro
Posicion: Delantero
Edad: 26.0
Estatura: 1.8
Promedio de edades: 24.6
Promedio de estaturas: 1.83
*/
