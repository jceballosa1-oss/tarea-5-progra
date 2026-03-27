import java.io.*;
import java.util.Scanner;

public class Ejercicio3_AgregarCSV {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            FileWriter fw = new FileWriter("restaurants.csv", true);
            PrintWriter pw = new PrintWriter(fw);

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Ciudad: ");
            String ciudad = sc.nextLine();

            System.out.print("Código Postal: ");
            String cp = sc.nextLine();

            pw.println(nombre + "," + ciudad + "," + cp);

            pw.close();
            System.out.println("Dato agregado");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}