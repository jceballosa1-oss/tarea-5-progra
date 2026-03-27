import java.io.File;
import java.util.Scanner;

public class Ejercicio1_InfoArchivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese ruta del archivo: ");
        String ruta = sc.nextLine();

        File archivo = new File(ruta);

        if (archivo.exists()) {
            System.out.println("Existe");
            System.out.println("Es directorio: " + archivo.isDirectory());

            if (archivo.isFile()) {
                System.out.println("Nombre: " + archivo.getName());
                System.out.println("Tamaño: " + archivo.length());
                System.out.println("Lectura: " + archivo.canRead());
                System.out.println("Escritura: " + archivo.canWrite());
            }
        } else {
            System.out.println("No existe");
        }
    }
}