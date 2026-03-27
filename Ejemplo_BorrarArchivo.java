import java.io.File;

public class Ejemplo_BorrarArchivo {
    public static void main(String[] args) {

        File archivo = new File("archivo.txt");

        if (archivo.exists()) {
            archivo.delete();
            System.out.println("Archivo eliminado");
        }
    }
}