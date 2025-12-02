public class Metodos {

    // --------------------- VALIDAR PESO ---------------------
    public static boolean validarPeso(double peso) {
        if(peso > 0 && peso <= 50) {
            return true;
        } else {
            return false;
        }
    }

    // --------------------- TARIFA BASE ---------------------
    public static double calcularTarifaBase(double peso) {
        if (peso > 0 && peso <= 1) {
            return 5;
        } else if (peso <= 5) {
            return 10;
        } else if (peso <= 20) {
            return 20;
        } else {
            return 50;
        }
    }

    // --------------------- RECARGO DISTANCIA ---------------------
    public static double calcularRecargoDistancia(int km) {
        if (km < 10) {
            return 0;
        } else if (km <= 50) {
            return 5;
        } else if (km <= 200) {
            return 15;
        } else {
            return 30;
        }
    }

    // --------------------- RECARGO POR TIPO ---------------------
    public static double calcularRecargoTipo(String tipo) {
        tipo = tipo.toLowerCase();
        switch (tipo) {
            case "normal":
                return 0;
            case "express":
                return 15;
            case "prioritario":
                return 30;
            default:
                return -1; // tipo inválido
        }
    }

    // --------------------- GENERAR RESUMEN ---------------------
    public static String generarResumen(double tarifaBase, double recargoDistancia,double recargoTipo, double totalFinal) {
        String separador = "";
        for (int i = 0; i < 30; i++) {
            separador += "-";
        }
        return "\n" + separador +
                "\n      RESUMEN DEL ENVÍO" +
                "\n" + separador +
                "\n Tarifa base: $" + tarifaBase +
                "\n Recargo por distancia: $" + recargoDistancia +
                "\n Recargo por tipo de envío: $" + recargoTipo +
                "\n------------------------------" +
                "\n TOTAL FINAL: $" + totalFinal +
                "\n" + separador;
    }
}
