import java.util.Scanner;

public class Principal {

    public static void main(String[] args) throws Exception {

        Scanner lectura = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 7) {

            Conversor.exibirMenu();
            opcion = lectura.nextInt();

            switch (opcion) {

                case 1:
                    Conversor.convertir("USD", "ARS");
                    break;

                case 2:
                    Conversor.convertir("ARS", "USD");
                    break;

                case 3:
                    Conversor.convertir("USD", "BRL");
                    break;

                case 4:
                    Conversor.convertir("BRL", "USD");
                    break;

                case 5:
                    Conversor.convertir("USD", "COP");
                    break;

                case 6:
                    Conversor.convertir("COP", "USD");
                    break;

                case 7:
                    System.out.println("Gracias por usar el conversor 🚀");
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }
    }
}
