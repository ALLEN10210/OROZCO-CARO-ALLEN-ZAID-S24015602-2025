import java.util.Scanner;
public class Ejercicio15{
	public static void main(String args[]){
	Scanner scanner = new Scanner(System.in);
	double notaNumerica;
	String valoracionLetras;
	System.out.println("--- Sistema de Calificación Universitaria ---");       
	System.out.print("Ingrese la nota numérica del estudiante (0.0 a 5.0): ");        
		if (scanner.hasNextDouble()){
		notaNumerica = scanner.nextDouble();    
		if (notaNumerica >= 0.0 && notaNumerica <= 5.0) {
		if (notaNumerica >= 0.0 && notaNumerica <= 1.0) {
			valoracionLetras = "P (Pésimo)";
		} else if (notaNumerica >= 1.1 && notaNumerica <= 2.0) {
			valoracionLetras = "M (Mal)";
		} else if (notaNumerica >= 2.1 && notaNumerica <= 2.9) {
			valoracionLetras = "R (Regular)";
		} else if (notaNumerica >= 3.0 && notaNumerica <= 4.0) {
			valoracionLetras = "B (Bien)";
		} else { // 4.1 a 5.0
			valoracionLetras = "E (Excelente)";
		}
				System.out.println("\n-------------------------------------------");
				System.out.printf("Nota ingresada: %.1f\n", notaNumerica);
				System.out.println("Valoración en letras: " + valoracionLetras + " 🎓");
				System.out.println("-------------------------------------------");
		} else {
				System.out.println("La nota debe estar en el rango de 0.0 a 5.0.");
		}
		} else {
				System.out.println("Entrada no válida. Por favor, ingrese un número.");
		}
	scanner.close();
	}
}