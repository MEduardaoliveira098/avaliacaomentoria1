import java.util.Scanner;
import java.util.Scanner;
public class prova1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Declaração das variáveis
        double[] notas = new double[8];
        double media1Bimestre, media2Bimestre, mediaSemestre1, mediaSemestre2, mediaFinal;

        // Entrada das notas
        System.out.println("Digite as 8 notas anuais do aluno:");

        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Cálculo das médias bimestrais
        media1Bimestre = (notas[0] + notas[1]) / 2;
        media2Bimestre = (notas[2] + notas[3]) / 2;

        // Cálculo das médias semestrais
        mediaSemestre1 = (media1Bimestre + media2Bimestre) / 2;

        // Cálculo das médias bimestrais do segundo semestre
        double media3Bimestre = (notas[4] + notas[5]) / 2;
        double media4Bimestre = (notas[6] + notas[7]) / 2;

        // Cálculo das médias semestrais do segundo semestre
        double MediaSemestre2 = (media3Bimestre + media4Bimestre) / 2;

        // Cálculo da média final
        mediaFinal = (mediaSemestre1 + MediaSemestre2) / 2;

        // Exibição dos resultados
        System.out.println("\nResultados:");
        System.out.println("1º Bimestre: " + media1Bimestre);
        System.out.println("2º Bimestre: " + media2Bimestre);
        System.out.println("1º Semestre: " + mediaSemestre1);
        System.out.println("----------------------");
        System.out.println("3º Bimestre: " + media3Bimestre);
        System.out.println("4º Bimestre: " + media4Bimestre);
        System.out.println("2º Semestre: " + MediaSemestre2);
        System.out.println("----------------------");
        System.out.println("Média Final: " + mediaFinal);

        // Determinação da situação do aluno
        if (mediaFinal >= 7.0) {
            System.out.println("Situação: Aprovado");
        } else if (mediaFinal >= 5.0) {
            System.out.println("Situação: Recuperação");
        } else {
            System.out.println("Situação: Reprovado");
        }

        scanner.close();
    }
}
