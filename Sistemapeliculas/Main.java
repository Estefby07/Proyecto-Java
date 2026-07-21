import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        GestorPeliculas gestor = new GestorPeliculas();


        System.out.println("================================");
        System.out.println(" SISTEMA DE PELÍCULAS ");
        System.out.println("================================");


        String continuar;


        do {

            System.out.println("\nIngrese los datos de la película");


            System.out.print("Título de la película: ");
            String titulo = teclado.nextLine();


            System.out.print("Año de lanzamiento: ");
            int anio = teclado.nextInt();

            teclado.nextLine(); // Limpia el salto de línea


            System.out.print("Género de la película: ");
            String genero = teclado.nextLine();



            Pelicula pelicula = new Pelicula(
                    titulo,
                    anio,
                    genero
            );


            gestor.agregarPelicula(pelicula);



            System.out.print("\n¿Desea agregar otra película? (si/no): ");
            continuar = teclado.nextLine();



        } while (continuar.equalsIgnoreCase("si"));



        // Ordenar las películas registradas

        gestor.ordenarPorAnio();



        // Mostrar lista ordenada

        gestor.mostrarPeliculas();



        teclado.close();

    }

}