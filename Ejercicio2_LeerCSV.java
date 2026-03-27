import java.io.*;

public class Ejercicio2_LeerCSV {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("restaurants.csv"));
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                if (datos.length > 2 && datos[2].startsWith("6")) {
                    System.out.println(linea);
                }
            }

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}