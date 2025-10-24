import java.util.Scanner;
	public class Ejercicio1{
		public static void main(String args[]){
			double metro, metro1, pulgadas, pies, pies1;
			Scanner sc = new Scanner(System.in);
			System.out.println("Escribe los metros a convertir en pulgadas");
			metro = sc.nextDouble();
			System.out.println("Escribe los metros a convertir en pies");
			metro1 = sc.nextDouble();
			pulgadas = 39.3701;
			pies = 3.2808;
			metro = metro*pulgadas;
			pies1 = metro1*pies;
			System.out.println(" El cambio en pulgadas es " + metro + " y en pies es " + pies1 );
	} 
}			