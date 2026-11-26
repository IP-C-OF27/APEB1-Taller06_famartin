import java.util.Scanner;

public class Ejercicio04_NominaEmpresa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nomEmp, reporte = "";
        int numDiasTra, contCiclo = 1;
        double costDia, total;

        while (contCiclo <= 5) {
            System.out.println("Ingrese el nombre del empleado: ");
            nomEmp = tcl.nextLine();

            System.out.println("Ingrese el numero de dias trabajado: ");
            numDiasTra = tcl.nextInt();

            System.out.println("Ingrese el costo del dia trabajado: ");
            costDia = tcl.nextDouble();
            tcl.nextLine();

            total = costDia * numDiasTra;

            reporte = reporte + nomEmp + "\t\t" + numDiasTra
                    + "\t\t$" + costDia + "\t\t$" + total + "\n";

            contCiclo++;
        }

        System.out.println("NOMBRE\t\tDIAS\t\tCOSTO DIA\tTOTAL");
        System.out.println(reporte);
    }
}