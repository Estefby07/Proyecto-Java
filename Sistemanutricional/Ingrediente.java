public class Ingrediente {

    // Atributos del ingrediente
    private String nombre;
    private double gramos;
    private String grupo;
    private double calorias;

    // Constructor
    public Ingrediente(String nombre, double gramos, String grupo) {
        this.nombre = nombre;
        this.gramos = gramos;
        this.grupo = grupo;
        this.calorias = calcularCalorias();
    }

    // Método privado para calcular las calorías
    private double calcularCalorias() {
        if (grupo == null) {
            return 0;
        }

        switch (grupo.trim().toLowerCase()) {

            case "proteina":
            case "proteína":
                return gramos * 4;

            case "carbohidrato":
                return gramos * 4;

            case "grasa":
                return gramos * 9;

            case "caloria":
            case "caloría":
                return gramos * 4;

            default:
                return 0;
        }
    }

    // Getters

    public String getNombre() {
        return nombre;
    }

    public double getGramos() {
        return gramos;
    }

    public String getGrupo() {
        return grupo;
    }

    public double getCalorias() {
        return calorias;
    }

    @Override
    public String toString() {
        return "Ingrediente: " + nombre +
                "\nGramos: " + gramos +
                "\nGrupo: " + grupo +
                "\nCalorías: " + calorias + " kcal";
    }

}