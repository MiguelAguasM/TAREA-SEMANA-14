/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calcular.descuento;

/**
 *
 * @author miguelaguas
 */
public class CalcularDescuento {
    
    //Este Metodo calcula el descuento
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        double descuento = montoTotal * (porcentajeDescuento / 100);
        return descuento; // se devuelve el valor del descuento
    }

    //Como requisito de la tarea, esta es la versio sobrecargada del metodo que recibe el monto y calcula el 10% de descuento por defecto
    public static double calcularDescuento(double montoTotal) {
        double descuento = montoTotal * 0.10;
        return descuento;
    }
    
    public static void main(String[] args) {
        
        //Se usa el metodo calcularDescuento de la version sobrecargada que calcula el descuento por defecto del 10%
        double montoTotal = 500;
        double descuento1 = calcularDescuento(montoTotal);
        double totalPagar1 = montoTotal - descuento1;

        System.out.println("Version sobrecargada aplica el Descuento del 10%");
        System.out.println("Monto total de la compra: $" + montoTotal);
        System.out.println("Descuento aplicado: $" + descuento1);
        System.out.println("Monto final a pagar: $" + totalPagar1);

        //Se usa el metodo calcularDescuento que calcula el descuento, en este caso el 30%
        double descuento2 = calcularDescuento(montoTotal, 30.0);
        double totalPagar2 = montoTotal - descuento2;

        System.out.println("\nAplica el Descuento del 30%");
        System.out.println("Monto total de la compra: $" + montoTotal);
        System.out.println("Descuento aplicado: $" + descuento2);
        System.out.println("Monto final a pagar: $" + totalPagar2);
    }
    
}
