import java.util.Scanner;
public class Ejercicio7{
	public static void main(String args[]) {
		double descuento, tf, tc;
		Scanner sc = new Scanner(System.in);
		System.out.println("Ingrese el total de la compra:");		
		tc = sc.nextDouble();
		descuento = tc * 0.15;
		tf = tc - descuento;
		System.out.printf("Descuento aplicado: $%.2f\n", descuento);
		System.out.printf("Total a pagar con el 15%% de descuento: $%.2f\n", tf);
		sc.close();
	}
}