import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.function.DoubleUnaryOperator;

public class Conversor {
    private record Opcion(String descripcion, String origen, String destino,
                          DoubleUnaryOperator formula) {}

    public static void main(String[] args) {
        Map<String, Opcion> opciones = new LinkedHashMap<>();
        opciones.put("1", new Opcion("Kilómetros a millas", "km", "mi",
                cantidad -> cantidad / 1.609344));
        opciones.put("2", new Opcion("Celsius a Fahrenheit", "°C", "°F",
                cantidad -> cantidad * 1.8 + 32));
        opciones.put("3", new Opcion("Kilogramos a libras", "kg", "lb",
                cantidad -> cantidad / 0.45359237));
        opciones.put("4", new Opcion("Centímetros a pulgadas", "cm", "in",
                cantidad -> cantidad / 2.54));
        // Conversiones disponibles.

        try (Scanner entrada = new Scanner(System.in)) {
            while (true) {
                System.out.println("\nConversor de unidades");
                opciones.forEach((numero, opcion) ->
                        System.out.println(numero + ". " + opcion.descripcion()));
                System.out.println("0. Salir");
                System.out.print("Opción: ");
                if (!entrada.hasNextLine()) {
                    return;
                }

                String numero = entrada.nextLine().trim();
                if (numero.equals("0")) {
                    return;
                }
                Opcion opcion = opciones.get(numero);
                if (opcion == null) {
                    System.out.println("Opción inválida.");
                    continue;
                }

                System.out.print("Cantidad en " + opcion.origen() + ": ");
                if (!entrada.hasNextLine()) {
                    return;
                }
                try {
                    double cantidad = Double.parseDouble(entrada.nextLine().trim().replace(',', '.'));
                    if (!Double.isFinite(cantidad)) {
                        System.out.println("Ingresa un número finito.");
                        continue;
                    }
                    double resultado = opcion.formula().applyAsDouble(cantidad);
                    if (!Double.isFinite(resultado)) {
                        System.out.println("Resultado fuera del rango numérico.");
                        continue;
                    }
                    System.out.printf(Locale.ROOT, "Resultado: %.6f %s%n", resultado, opcion.destino());
                } catch (NumberFormatException error) {
                    System.out.println("Cantidad inválida.");
                }
            }
        }
    }
}