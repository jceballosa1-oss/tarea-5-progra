import java.io.File;

public class Ejemplo_FileInfo {
    public static void main(String[] args) {

        File fichero = new File("archivo.txt");

        if (fichero.exists()) {
            System.out.println("Nombre: " + fichero.getName());
            System.out.println("Ruta: " + fichero.getPath());
            System.out.println("Ruta absoluta: " + fichero.getAbsolutePath());
            System.out.println("Lectura: " + fichero.canRead());
            System.out.println("Escritura: " + fichero.canWrite());
            System.out.println("Tamaño: " + fichero.length());
        }
    }
}