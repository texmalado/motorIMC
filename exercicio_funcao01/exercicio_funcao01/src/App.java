import java.util.Scanner;
public class App {
    public static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }
    public static String classificarIMC(double imc) {
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 25) {
            return "Peso normal";
        } else if (imc < 30) {
            return "Sobrepeso";
        } else if (imc < 35) {
            return "Obesidade grau 1";
        } else if (imc < 40) {
            return "Obesidade grau 2";
        } else {
            return "Obesidade grau 3";
        }
    }
    public static void main(String[] args) throws Exception {
        // Nome: Rafael Caetano Braga
        // Matrícula: 1261937255

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu peso (Kg): ");
        double peso = scanner.nextDouble();

        System.out.print("Digite sua altura (m): ");
        double altura = scanner.nextDouble();

        double resultadoIMC = calcularIMC(peso, altura);
        String classificacaoIMC = classificarIMC(resultadoIMC);

        System.out.printf("Seu IMC é: %.2f\n", resultadoIMC);
        System.out.println("Classificação: " + classificacaoIMC);

        scanner.close();
    }
}
