import java.util.ArrayList;
import java.util.Comparator;

public class GestorPeliculas {

    // Lista donde se almacenarán las películas
    private ArrayList<Pelicula> peliculas;


    // Constructor
    public GestorPeliculas() {

        peliculas = new ArrayList<>();

    }


    // Método para agregar películas a la lista
    public void agregarPelicula(Pelicula pelicula) {

        peliculas.add(pelicula);

    }


    // Método para ordenar películas por año de lanzamiento
    public void ordenarPorAnio() {

        peliculas.sort(Comparator.comparingInt(
                Pelicula::getAnioLanzamiento
        ));

    }


    // Método para mostrar todas las películas
    public void mostrarPeliculas() {

        System.out.println("\n================================");
        System.out.println(" LISTA DE PELÍCULAS ORDENADAS ");
        System.out.println("================================");


        if (peliculas.isEmpty()) {

            System.out.println("No existen películas registradas.");

            return;

        }


        for (Pelicula pelicula : peliculas) {

            System.out.println("----------------------------");

            System.out.println(pelicula);

        }


        System.out.println("----------------------------");

    }

}