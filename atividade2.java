import java.util.Scanner;

public class questao02 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita a temeperatura em Celsius ao usuário
        System.out.println("Digite a temperatura em graus Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // Converter Celsius para Fahrenheit
        double fahrenheit = (celsius * 9/5) + 32;

        // Converter Celsius para Kelvin
        double Kelvin = celsius + 273.15;

        // Exibe os resultados
        System.out.println("\nTemperatura em Celsius: " + String.format("%.2f" , celsius) + " °C");
        System.out.println("Temperatura em Fahrenheit: " + String.format("%.2f" , fahrenheit) + " °F");
        System.out.println("Temperatura em Kelvin: ") + " K");

