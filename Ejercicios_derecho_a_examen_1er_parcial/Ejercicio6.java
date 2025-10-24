import java.util.Scanner;
public class Ejercicio6{
	public static void main(String args[]){
	double ph, pm;
	int te, hombres, mujeres;
	Scanner sc = new Scanner(System.in);
		System.out.println("Ingresar cantidad de hombres: ");
		hombres = sc.nextInt();
		System.out.println("Ingresar cantidad de mujeres: ");
		mujeres = sc.nextInt();
		te = hombres + mujeres;
		ph = (hombres * 100)/te;
		pm = (mujeres * 100)/te;
		System.out.println("Porcentaje de hombres: " + ph);
		System.out.println("Porcentaje de mujeres: " + pm);
        sc.close();
    }
}