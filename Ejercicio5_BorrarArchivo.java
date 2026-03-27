import java.io.File;
import java.util.Scanner;

public class Ejercicio5_BorrarArchivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ruta del archivo: ");
        String ruta = sc.nextLine();

        File archivo = new File(ruta);

        if (archivo.exists()) {
            archivo.delete();
            System.out.println("Archivo eliminado");
        } else {
            System.out.println("No existe");
        }
    }
}