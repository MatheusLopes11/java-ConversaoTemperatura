import java.util.*;

public class Main {

    public static void main (String[] args) {

        Locale.setDefault(Locale.US);

        Scanner entrada = new Scanner(System.in);

        System.out.println("------------------------");
        System.out.println("CONVERSOR DE TEMPERATURA");
        System.out.println("------------------------");
        System.out.println();

        System.out.println("Digite a temperatura: ");
        double temp = entrada.nextDouble();
        System.out.println();

        System.out.println("Deseja converter para: \n" +
                "1 - Fahrenheit \n" +
                "2 - Celsius    \n");
        int escala = entrada.nextInt();
        System.out.println();

        boolean valido = (escala == 1 || escala == 2);

        double resultado = (escala == 1)
                ? temp * 1.8 + 32
                : (temp - 32) / 1.8;

        String escolha = (escala == 1) ? "°F" : "°C";

        System.out.println(
                valido
                        ? String.format("Temperatura: %.2f %s", resultado, escolha)
                        : "Entrada inválida!"
        );

        entrada.close();
    }

}
