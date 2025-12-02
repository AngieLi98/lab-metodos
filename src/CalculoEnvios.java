import java.util.Locale;

public class CalculoEnvios {

    public static boolean validarPeso(double peso) {
        return (peso > 0 && peso <= 50);
    }

        public static double calcularTarifaBase ( double peso){
            if (peso > 0 && peso <= 1) {
                return 5;
            } else if (peso > 1 && peso <= 5) {
                return 10;
            } else if (peso > 5 && peso <= 20) {
                return 20;
            } else if (peso > 20 && peso <= 50) {
                return 50;
            }
            return 0;
        }

        public static int calcularRecargoDistancia ( int km){
            if (km < 10) {
                return 0;
            } else if (km >= 10 && km <= 50) {
                return 5;
            } else if (km > 50 && km <= 200) {
                return 15;
            } else if (km > 200) {
                return 30;
            }
            return 0;
        }

        public static int calcularRecargoTipo (String tipo){
            switch (tipo.toLowerCase()) {
                case "normal":
                    return 0;
                case "express":
                    return 15;
                case "prioritario":
                    return 30;
                default:
                    return 0;
            }
        }

        public static String generarResumen ( double peso, int km, String tipo){

            double tarifaBase = calcularTarifaBase(peso);
            int recargoDistancia = calcularRecargoDistancia(km);
            int recargoTipo = calcularRecargoTipo(tipo);

            double total = tarifaBase + recargoDistancia + recargoTipo;

            String guiones = "";
            for (int i = 0; i < 30; i++) {
                guiones += "-";
            }

            String resumen =
                    guiones + "\n" +
                            "Tarifa base: " + tarifaBase + "\n" +
                            "Recargo por distancia: " + recargoDistancia + "\n" +
                            "Recargo por tipo: " + recargoTipo + "\n" +
                            "TOTAL FINAL: " + total + "\n" +
                            guiones;

            return resumen;
        }
}

