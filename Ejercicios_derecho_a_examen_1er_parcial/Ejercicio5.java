import java.util.Scanner;
class Ejercicio5{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int temperatura;
		double far, tab;
		System.out.println(" Escribe la temperatura a convertir ");
		T = sc.nextInt();
		far = (temperatura * 1.8) +32;
		tab = temperatura + 273.15;
		System.out.println(T + "°C es en farenheit: " + far + "°F");
		System.out.println(T + "°C es en temperatura absoluta: " + tab + "°K");
	}
}