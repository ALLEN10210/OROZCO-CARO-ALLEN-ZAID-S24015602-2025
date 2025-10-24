import java.util.Scanner;
public class Ejercicio17{
	public static void main(String args[]){
		Scanner scanner = new Scanner(System.in);  
		System.out.print("Ingrese un número entero N: ");      
		if (!scanner.hasNextInt()) {
		System.out.println("Error: La entrada no es un número entero válido.");
		scanner.close();
		return;
		}
		int N = scanner.nextInt();
			scanner.close(); 
			System.out.println("\nEl número ingresado es: " + N);
			boolean esPrimo = esNumeroPrimo(N);
		if (esPrimo) {
			System.out.println("Mensaje: El número " + N + " ES un número Primo. ");
		} else {	
			System.out.println("Mensaje: El número " + N + " NO es un número Primo. ");
		}
	}
		public static boolean esNumeroPrimo(int numero) {
        	if (numero <= 1) {
		return false;
	}
        	if (numero == 2) {
		return true;
	}
		if (numero % 2 == 0) {
		return false;
	}
		int limite = (int) Math.sqrt(numero);
		for (int i = 3; i <= limite; i += 2) {
		if (numero % i == 0) {
		return false;
		}
		}
		return true; 
	}
}