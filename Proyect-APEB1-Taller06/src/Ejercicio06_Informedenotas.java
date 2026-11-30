import java.util.Scanner;
/*
Informe de notas: Generar un programa Java que permita ingresar 4 estudiantes; 
por cada uno de ellos ingresa el nombre del estudiante, el promedio de ciclo. 
Presentar el siguiente informe
NOMBRE DEL ESTUDIANTE	 PROMEDIO	         ESTADO
Estudiante 1	           10	                Aprobado
Estudiante 2	           6.9	                Reprobado
Estudiante 3	           7	                Aprobado
Estudiante 4               5	                Reprobado
Atención : con base al valor del promedio, usted debe asignar en cada registro
el ESTADO de: Aprobado o Reprobado . (Nota: se reprueba cuando la nota es menor
a 7 pts.)
 * @author Felipe
 */
public class Ejercicio06_Informedenotas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String resultado;
        int indice;
        for (indice = 1; indice <= 4; indice++) {
            System.out.println("Estudiante " + indice);
            String alumno;
            do {
                System.out.print("Ingrese el nombre del estudiante: ");
                alumno = teclado.nextLine();
            } while (alumno.trim().isEmpty());
            double nota;
            do {
                System.out.print("Ingrese el promedio de ciclo: ");
                nota = teclado.nextDouble();
            } while (nota < 0 || nota > 10 || !Double.isFinite(nota));
            teclado.nextLine();
            if (nota < 7)
                resultado = "REPROBADO";
            else
                resultado = "APROBADO";
            System.out.println(indice + ". Nombre: " + alumno
                    + " Promedio: " + nota + " Estado: " + resultado);
        }
    }
}
/**
 * EVIDENCIA DEL RUN (prueba con datos nuevos):
run:
Estudiante 1
Ingrese el nombre del estudiante: Camila
Ingrese el promedio de ciclo: 9.5
1. Nombre: Camila Promedio: 9.5 Estado: APROBADO
Estudiante 2
Ingrese el nombre del estudiante: David
6.5
Elena
Ingrese el promedio de ciclo: 7
2. Nombre: David Promedio: 6.5 Estado: REPROBADO
Estudiante 3
Ingrese el nombre del estudiante: Jorge
Ingrese el promedio de ciclo: 4.8
3. Nombre: Elena Promedio: 7.0 Estado: APROBADO
Estudiante 4
Ingrese el nombre del estudiante: Ingrese el promedio de ciclo: 4. Nombre: Jorge Promedio: 4.8 Estado: REPROBADO
*/
