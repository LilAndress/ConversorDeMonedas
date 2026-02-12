import java.util.Scanner;

public class Conversor {

    public static void exibirMenu() {

        System.out.println("""
        ***********************************************************
        Sea bienvenido/a al Conversor de Moneda =)

        1) Dólar ==> Peso argentino
        2) Peso argentino ==> Dólar
        3) Dólar ==> Real brasileño
        4) Real brasileño ==> Dólar
        5) Dólar ==> Peso colombiano
        6) Peso colombiano ==> Dólar
        7) Salir

        Elija una opción válida:
        ***********************************************************
        """);
    }

    public static void convertir(String base, String destino)
            throws Exception {

        Scanner lectura = new Scanner(System.in);

        System.out.println("Ingrese el valor que desea convertir:");
        double cantidad = lectura.nextDouble();

        ConsultarAPI consulta = new ConsultarAPI();
        ExchangeRateResponse datos = consulta.obtenerTasas(base);

        double tasa = datos.getConversion_rates().get(destino);

        double resultado = cantidad * tasa;

        System.out.println("Resultado: " + resultado + " " + destino);
        System.out.println();
    }
}