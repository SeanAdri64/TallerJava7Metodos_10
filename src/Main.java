import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double peso;
        // ----------- 1. Pedir PESO con validación do-while -----------
        do {
            System.out.print("Ingrese el peso del paquete (kg): ");
            peso = sc.nextDouble();
            if (!Metodos.validarPeso(peso)) {
                System.out.println("❌ Peso inválido. Debe ser > 0 y ≤ 50 kg.");
            }
        } while (!Metodos.validarPeso(peso));
        // ----------- 2. Pedir DISTANCIA -----------
        System.out.print("Ingrese la distancia en km: ");
        int distancia = sc.nextInt();
        sc.nextLine(); // limpiar buffer
        // ----------- 3. Pedir TIPO DE ENVÍO -----------
        String tipo;
        double recargoTipo;
        do {
            System.out.print("Ingrese tipo de envío (normal, express, prioritario): ");
            tipo = sc.nextLine();
            recargoTipo = Metodos.calcularRecargoTipo(tipo);
            if (recargoTipo == -1) {
                System.out.println("❌ Tipo inválido. Intente nuevamente.");
            }
        } while (recargoTipo == -1);
        // ----------- 4. Llamar funciones de cálculo -----------
        double tarifaBase = Metodos.calcularTarifaBase(peso);
        double recargoDistancia = Metodos.calcularRecargoDistancia(distancia);
        double total = tarifaBase + recargoDistancia + recargoTipo;
        // ----------- 5. Llamar a generarResumen() -----------
        String resumen = Metodos.generarResumen(
                tarifaBase,
                recargoDistancia,
                recargoTipo,
                total
        );
        // ----------- 6. Imprimir resultado final -----------
        System.out.println(resumen);
    }
}
