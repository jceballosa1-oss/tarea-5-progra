import java.io.*;

public class Ejemplo_LeerArchivo {
    public static void main(String[] args) {

        try {
            BufferedReader br = new BufferedReader(new FileReader("archivo.txt"));
            String linea;

            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}