import java.util.Scanner;
public class Ejercicio9{
	public static void main(String args[]){
		double sa, incremento, ns;
		Scanner scanner = new Scanner(System.in);
		System.out.print("Ingrese el salario anterior del obrero: ");
		sa = scanner.nextDouble();
		incremento = sa * 0.25;
		ns = sa + incremento;
		System.out.printf("Incremento aplicado: $%.2f\n", incremento);
		System.out.printf("Nuevo salario del obrero: $%.2f\n", ns);
        sc.close();
    }
}