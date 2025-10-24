import java.util.Scanner;
public class Ejercicio8{
	public static void main(String args[]) {
		double capital, tm, ganancia, tg;
		Scanner sc = new Scanner(System.in);
		System.out.print("Ingrese el capital que desea invertir: $");
		capital = sc.nextDouble();
		tm = 0.02;
		ganancia = capital * tm;
        	tg = capital + ganancia;
		System.out.printf("Ganancia después de un mes: $%.2f\n", ganancia);
		System.out.printf("Total después de un mes: $%.2f\n", tg);
		sc.close();
	}
}