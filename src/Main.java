import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n--- Calcular Envio ---");
        double peso;
        int km;
        String tipo;

        do {
            System.out.print("Ingrese el peso del envío (0 - 50 kg): ");
            peso = scanner.nextDouble();
            scanner.nextLine();

            if (!CalculoEnvios.validarPeso(peso)) {
                System.out.println("Peso invalido. Debe ser de 0 a 50 kg: ");
            }

        } while (!CalculoEnvios.validarPeso(peso));

        do {
            System.out.print("Ingrese la distancia del envío en km (numero entero positivo): ");
            km = scanner.nextInt();
            scanner.nextLine();

            if (km <= 0) {
                System.out.println("La distancia debe ser un numero entero positivo: ");
            }

        } while (km <= 0);


        boolean tipoValido = false;

        do {
            System.out.print("Ingrese el tipo de envío (normal / express / prioritario): ");
            tipo = scanner.nextLine().toLowerCase();

            int recargo = CalculoEnvios.calcularRecargoTipo(tipo);

            if (recargo == 0 && !tipo.equals("normal")) {
                System.out.println("Tipo invalido. Intente nuevamente.");
            } else {
                tipoValido = true;
            }

        } while (!tipoValido);

        String resumen = CalculoEnvios.generarResumen(peso, km, tipo);
        System.out.println(resumen);
    }
}