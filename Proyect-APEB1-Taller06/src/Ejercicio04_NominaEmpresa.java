import java.util.Scanner;
/*
Nómina empresa: Realizar un programa Java que permita pedir por teclado el 
nombre de 5 empleados. Por cada empleado se debe solicitar el nombre, número
de días trabajados y costo del día de trabajo. Calcular el valor a cancelar 
por la empresa para cada empleado. Presentar un informe como el siguiente:
NOMBRE	NUMERO DE DÍAS TRABAJADOS    COSTO DEL DÍA	CANTIDAD A CANCELAR
Nombre 1	10	                  2,5                25 $
Nombre 2	11	                  2 dólares	     22 dólares
Nombre 3	9	                  $3	             27 dólares
Nombre 4	5	                  4 dólares	     20 $
Nombre 5	12	                  2 dólares	     24 dólares
 * @author Felipe
 */
public class Ejercicio04_NominaEmpresa {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String empleado, informe = "";
        int dias, numero = 1;
        double pagoDia, sueldo;

        while (numero <= 5) {
            do {
                System.out.println("Ingrese el nombre de empleado: ");
                empleado = teclado.nextLine();
            } while (empleado.trim().isEmpty());

            do {
                System.out.println("Ingrese el numero de dias trabajados: ");
                dias = teclado.nextInt();
            } while (dias < 0);

            do {
                System.out.println("Ingrese el costo de cada dia trabajado: ");
                pagoDia = teclado.nextDouble();
            } while (pagoDia < 0 || !Double.isFinite(pagoDia));
            teclado.nextLine();

            sueldo = pagoDia * dias;
            informe = informe + empleado + "\t\t" + dias
                    + "\t\t$" + pagoDia + "\t\t$" + sueldo + "\n";

            numero++;
        }

        System.out.println("NOMBRE\t\tDIAS\t\tCOSTO DIA\tTOTAL");
        System.out.println(informe);
    }
}
/***
 * EVIDENCIA DEL RUN (prueba con datos nuevos):
run:
Ingrese el nombre de empleado: 
Carlos
Ingrese el numero de dias trabajados: 
12
Ingrese el costo de cada dia trabajado: 
3.5
Ingrese el nombre de empleado: 
Daniel
Ingrese el numero de dias trabajados: 
8
Ingrese el costo de cada dia trabajado: 
5
Ingrese el nombre de empleado: 
Lucia
Ingrese el numero de dias trabajados: 
15
Ingrese el costo de cada dia trabajado: 
4
Ingrese el nombre de empleado: 
Mateo
Ingrese el numero de dias trabajados: 
6
Ingrese el costo de cada dia trabajado: 
7
Ingrese el nombre de empleado: 
Valeria
Ingrese el numero de dias trabajados: 
10
Ingrese el costo de cada dia trabajado: 
6
NOMBRE		DIAS		COSTO DIA	TOTAL
Carlos		12		$3.5		$42.0
Daniel		8		$5.0		$40.0
Lucia		15		$4.0		$60.0
Mateo		6		$7.0		$42.0
Valeria		10		$6.0		$60.0

*/
