import java.io.*;

public class Ejercicio4_CopiarCSV {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("restaurants.csv"));
            PrintWriter pw = new PrintWriter(new FileWriter("Restaurants2.csv"));

            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                if (!(datos.length > 2 && datos[2].startsWith("6"))) {
                    pw.println(linea);
                }
            }

            br.close();
            pw.close();

            System.out.println("Copia creada");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}