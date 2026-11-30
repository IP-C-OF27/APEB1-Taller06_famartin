import java.util.Scanner;
/*
 Factura de compras: Una empresa de comercialización de computadoras realiza
el proceso de venta haciendo un descuento por tipo de cliente:
Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso de que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar los 
siguientes datos:
Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente informe:
Cliente tipo 1, compra computadora con precio $100
 * @author Felipe
 */
public class Ejercicio07_Facturadecompras {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int venta;
        double rebaja, importe;
        for (venta = 1; venta <= 7; venta++) {
            System.out.println("Cliente " + venta);
            String comprador;
            do {
                System.out.print("Nombre del cliente: ");
                comprador = teclado.nextLine();
            } while (comprador.trim().isEmpty());
            double precio;
            do {
                System.out.print("Costo de la computadora: ");
                precio = teclado.nextDouble();
            } while (precio < 0 || !Double.isFinite(precio));
            int categoria;
            System.out.print("Tipo de cliente: ");
            while (!teclado.hasNextInt()) {
                teclado.next();
                System.out.print("Tipo de cliente: ");
            }
            categoria = teclado.nextInt();
            teclado.nextLine();
            switch (categoria) {
                case 1:
                    rebaja = 0.10;
                    break;
                case 2:
                    rebaja = 0.20;
                    break;
                default:
                    rebaja = 0;
                    break;
            }
            importe = precio - (precio * rebaja);
            System.out.println(venta + ". Cliente: " + comprador
                    + " Tipo: " + categoria
                    + " Precio del computador: $" + precio
                    + " Descuento: " + (rebaja * 100) + "%"
                    + " Precio Final: $" + importe);
        }
    }
}
/**
 * EVIDENCIA DEL RUN (prueba con datos nuevos):
run:
Cliente 1
Nombre del cliente: Laura
Costo de la computadora: 150
Tipo de cliente: 1
1. Cliente: Laura Tipo: 1 Precio del computador: $150.0 Descuento: 10.0% Precio Final: $135.0
Cliente 2
Nombre del cliente: Miguel
Costo de la computadora: 250
2
Nicolas
Tipo de cliente: 800
2. Cliente: Miguel Tipo: 2 Precio del computador: $250.0 Descuento: 20.0% Precio Final: $200.0
Cliente 3
Nombre del cliente: Costo de la computadora: 3
Tipo de cliente: Andrea
450
3. Cliente: Nicolas Tipo: 3 Precio del computador: $800.0 Descuento: 0.0% Precio Final: $800.0
Cliente 4
Nombre del cliente: Costo de la computadora: Tipo de cliente: 1
Gabriel
4. Cliente: Andrea Tipo: 1 Precio del computador: $450.0 Descuento: 10.0% Precio Final: $405.0
Cliente 5
Nombre del cliente: 600
Costo de la computadora: 4
Tipo de cliente: Isabel
900
2
5. Cliente: Gabriel Tipo: 4 Precio del computador: $600.0 Descuento: 0.0% Precio Final: $600.0
Cliente 6
Pedro
Nombre del cliente: Costo de la computadora: Tipo de cliente: 350
6. Cliente: Isabel Tipo: 2 Precio del computador: $900.0 Descuento: 20.0% Precio Final: $720.0
Cliente 7
Nombre del cliente: Costo de la computadora: 5
Tipo de cliente: 7. Cliente: Pedro Tipo: 5 Precio del computador: $350.0 Descuento: 0.0% Precio Final: $350.0
*/
