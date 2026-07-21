public class Pelicula {

    // Atributos de la película
    private String titulo;
    private int anioLanzamiento;
    private String genero;


    // Constructor
    public Pelicula(String titulo, int anioLanzamiento, String genero) {

        this.titulo = titulo;
        this.anioLanzamiento = anioLanzamiento;
        this.genero = genero;

    }


    // Métodos Getters

    public String getTitulo() {

        return titulo;

    }


    public int getAnioLanzamiento() {

        return anioLanzamiento;

    }


    public String getGenero() {

        return genero;

    }


    // Método para mostrar la información de la película

    @Override
    public String toString() {

        return "Título: " + titulo +
                "\nAño de lanzamiento: " + anioLanzamiento +
                "\nGénero: " + genero;

    }

}