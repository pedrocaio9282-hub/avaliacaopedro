import java.util.Scanner;

public class avaliacao1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8];

        System.out.println("Digite as 8 notas anuais:");

        // Entrada das notas
        for(int i = 0; i < 8; i++){
            System.out.print("Nota " + (i+1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Cálculo das médias bimestrais
        double[] mediasBimestrais = new double[4];
        for(int i = 0; i < 4; i++){
            mediasBimestrais[i] = (notas[i*2] + notas[i*2 + 1]) / 2.0;
        }

        // Cálculo das médias semestrais
        double media1Semestre = (mediasBimestrais[0] + mediasBimestrais[1]) / 2.0;
        double media2Semestre = (mediasBimestrais[2] + mediasBimestrais[3]) / 2.0;

        // Média final anual
        double mediaFinal = (media1Semestre + media2Semestre) / 2.0;

        // Exibição dos resultados
        System.out.println("\n=== RESULTADOS ===");
        for(int i = 0; i < 4; i++){
            System.out.println("Média do " + (i+1) + "º bimestre: " + mediasBimestrais[i]);
        }

        System.out.println("Média do 1º semestre: " + media1Semestre);
        System.out.println("Média do 2º semestre: " + media2Semestre);
        System.out.println("Média final anual: " + mediaFinal);
        
        sc.close();
    }
}
