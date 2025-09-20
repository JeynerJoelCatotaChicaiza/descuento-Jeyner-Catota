public class descuentodel10 {

    public static double calcular_descuento(double montoTotal) {
        return calcular_descuento(montoTotal, 10);
    }

    public static double calcular_descuento(double montoTotal, double porcentaje) {
        return montoTotal * (porcentaje / 100);
    }

    public static void main(String[] args) {
        double compra1 = 200;
        double descuento1 = calcular_descuento(compra1);
        double total1 = compra1 - descuento1;
        System.out.println("Compra 1:");
        System.out.println("Monto: $" + compra1);
        System.out.println("Descuento: $" + descuento1);
        System.out.println("Total a pagar: $" + total1);
        System.out.println();

        double compra2 = 150;
        double descuento2 = calcular_descuento(compra2, 20);
        double total2 = compra2 - descuento2;
        System.out.println("Compra 2:");
        System.out.println("Monto: $" + compra2);
        System.out.println("Descuento: $" + descuento2);
        System.out.println("Total a pagar: $" + total2);
    }
}
