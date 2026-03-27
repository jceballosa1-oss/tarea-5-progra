import java.util.Scanner;

class Archivo {
    String titulo;
    String detalle;
    String genero;
}

public class LibreriaArchivos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Archivo[] lista = new Archivo[100];
        int contador = 0;
        int opcion;

        do {
            System.out.println("\n1. Agregar");
            System.out.println("2. Listar");
            System.out.println("3. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    Archivo a = new Archivo();

                    System.out.print("Titulo: ");
                    a.titulo = sc.nextLine();

                    System.out.print("Detalle: ");
                    a.detalle = sc.nextLine();

                    System.out.print("Genero: ");
                    a.genero = sc.nextLine();

                    lista[contador++] = a;
                    break;

                case 2:
                    for (int i = 0; i < contador; i++) {
                        System.out.println(lista[i].titulo + " - " + lista[i].detalle + " - " + lista[i].genero);
                    }
                    break;
            }

        } while (opcion != 3);
    }
}