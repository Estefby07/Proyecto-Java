import java.util.ArrayList;

public class CalculadoraNutricional {

    // Lista donde se almacenarán todos los ingredientes
    private ArrayList<Ingrediente> ingredientes;


    // Constructor
    public CalculadoraNutricional() {
        ingredientes = new ArrayList<>();
    }


    // Método para agregar un ingrediente a la lista
    public void agregarIngrediente(Ingrediente ingrediente) {
        ingredientes.add(ingrediente);
    }


    // Método que calcula el total de calorías de la comida
    public double calcularTotalCalorias() {

        double total = 0;

        for (Ingrediente ingrediente : ingredientes) {

            total += ingrediente.getCalorias();

        }

        return total;
    }


    // Método para mostrar todos los ingredientes registrados
    public void mostrarResumen() {

        System.out.println("\n===== RESUMEN NUTRICIONAL =====");


        if (ingredientes.isEmpty()) {

            System.out.println("No hay ingredientes registrados.");

            return;
        }


        for (Ingrediente ingrediente : ingredientes) {

            System.out.println("----------------------------");

            System.out.println(ingrediente);

        }


        System.out.println("----------------------------");

        System.out.println("Total de calorías: "
                + calcularTotalCalorias() + " kcal");

    }


    // Método para evaluar si la comida es aceptable
    public String evaluarComida() {

        double calorias = calcularTotalCalorias();


        if (calorias < 600) {

            return "La comida es ligera.";

        } 
        else if (calorias >= 600 && calorias <= 1200) {

            return "La comida tiene un valor nutricional aceptable.";

        } 
        else {

            return "La comida supera el rango recomendado.";

        }

    }

}