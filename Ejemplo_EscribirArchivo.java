import java.io.*;

public class Ejemplo_EscribirArchivo {
    public static void main(String[] args) {

        try {
            PrintWriter pw = new PrintWriter(new FileWriter("archivo.txt"));

            for (int i = 1; i <= 5; i++) {
                pw.println("Linea " + i);
            }

            pw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}