import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        CalculadoraNutricional calculadora = new CalculadoraNutricional();


        System.out.println("================================");
        System.out.println(" SISTEMA NUTRICIONAL ");
        System.out.println("================================");


        String continuar;


        do {

            System.out.println("\nIngrese los datos del ingrediente");


            System.out.print("Nombre del ingrediente: ");
            String nombre = teclado.nextLine();


            System.out.print("Cantidad en gramos: ");
            double gramos = teclado.nextDouble();

            teclado.nextLine(); // Limpia el salto de línea


            System.out.println("\nSeleccione el grupo nutricional:");
            System.out.println("1. Proteína");
            System.out.println("2. Carbohidrato");
            System.out.println("3. Grasa");
            System.out.println("4. Caloría");


            System.out.print("Opción: ");
            int opcion = teclado.nextInt();

            teclado.nextLine();


            String grupo;


            switch(opcion) {

                case 1:
                    grupo = "Proteína";
                    break;

                case 2:
                    grupo = "Carbohidrato";
                    break;

                case 3:
                    grupo = "Grasa";
                    break;

                case 4:
                    grupo = "Caloría";
                    break;

                default:
                    grupo = "Desconocido";
                    break;
            }


            Ingrediente ingrediente = new Ingrediente(
                    nombre,
                    gramos,
                    grupo
            );


            calculadora.agregarIngrediente(ingrediente);


            System.out.print("\n¿Desea agregar otro ingrediente? (si/no): ");
            continuar = teclado.nextLine();


        } while (continuar.equalsIgnoreCase("si"));



        // Mostrar resultados finales

        calculadora.mostrarResumen();


        System.out.println("\nEvaluación:");
        System.out.println(calculadora.evaluarComida());


        teclado.close();

    }

}