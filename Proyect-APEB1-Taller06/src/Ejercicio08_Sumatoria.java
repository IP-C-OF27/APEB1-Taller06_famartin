import java.util.Scanner;
/*
 Serie numérica 3: Generar e imprimir la siguiente serie y su sumatoria:
sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
 * @author Felipe
 */
public class Ejercicio08_Sumatoria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int termino;
        double acumulado = 0;
        for (termino = 1; termino <= 10; termino++) {
            if (termino % 2 != 0) {
                System.out.print("-1/" + termino);
                acumulado = acumulado - (1.0 / termino);
            } else {
                System.out.print("+1/" + termino);
                acumulado = acumulado + (1.0 / termino);
            }
        }
        System.out.printf("\nSumatoria = %.2f\n", acumulado);
    }
 }
/**
 * EVIDENCIA DEL RUN (prueba con datos nuevos):
run:
-1/1+1/2-1/3+1/4-1/5+1/6-1/7+1/8-1/9+1/10
Sumatoria = -0.65
*/
