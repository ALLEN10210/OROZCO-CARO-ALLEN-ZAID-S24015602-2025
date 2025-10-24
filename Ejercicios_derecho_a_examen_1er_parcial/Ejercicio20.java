import java.util.Scanner;
public class Ejercicio20{
	public static void main(String args[]){
		double tc, md,tp;
		int na;
		Scanner sc = new Scanner(System.in);
		System.out.print("Ingrese el total de la compra: $");
		tc = sc.nextDouble();
		System.out.println("Escoge un número al azar del 1 al 100");
		na = sc.nextInt();
		System.out.println("--- Proceso de Promoción ---");
		System.out.println("Número escogido al azar: " + na);
		if (na < 74)
		{
			System.out.println("El número " + na + " es MENOR que 74.");
			System.out.println("Ganaste el 15% de descuento");
			md = tc * .15;
		}
		else
		{
			System.out.println("El número " + na + " es MAYOR o IGUAL a 74.");
			System.out.println("Ganaste el 20% de descuento");
			md = tc * .20;
		}
		tp = tc - md;       
		System.out.println("\n===== Resultados ====");
		System.out.printf("Total de la Compra: $%.2f%n", tc);
		System.out.printf("Monto Descontado: $%.2f%n", md);
		System.out.printf("Total a Pagar: $%.2f%n", tp);
		sc.close();
	}
}