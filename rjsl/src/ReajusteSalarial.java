import java.util.Locale;
import java.util.Scanner;
import java.text.NumberFormat;

public class ReajusteSalarial {
    public static void main(String[] args) {
        Locale localeBR = new Locale("pt", "BR");
        NumberFormat moeda = NumberFormat.getCurrencyInstance(localeBR);

        Scanner sc = new Scanner(System.in);
        System.out.print("Informe o salário atual (R$): ");
        String entrada = sc.nextLine().trim();

        // Permite vírgula como separador decimal
        entrada = entrada.replace(".", "").replace(",", ".");
        double salarioAtual;
        try {
            salarioAtual = Double.parseDouble(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Digite um número, por exemplo: 280,00");
            sc.close();
            return;
        }

        // Definição dos percentuais de aumento por faixa
        double percentualAumento;
        if (salarioAtual <= 280.00) {
            percentualAumento = 20.0;
        } else if (salarioAtual < 700.00) {
            percentualAumento = 15.0;
        } else if (salarioAtual < 1500.00) {
            percentualAumento = 10.0;
        } else {
            percentualAumento = 5.0;
        }

        // Cálculos do reajuste
        double valorAumento = salarioAtual * (percentualAumento / 100.0);
        double novoSalario = salarioAtual + valorAumento;

        // Inflação do período
        double inflacaoPercentual = 3.8;
        double aumentoReal = percentualAumento - inflacaoPercentual;
        double valorAumentoReal = salarioAtual * (aumentoReal / 100.0);

        // Saída formatada
        System.out.println("\n--- Resultado ---");
        System.out.println("Salário antes do reajuste: " + moeda.format(salarioAtual));
        System.out.println("Percentual de aumento aplicado: " + String.format(Locale.US, "%.1f", percentualAumento) + "%");
        System.out.println("Valor do aumento: " + moeda.format(valorAumento));
        System.out.println("Novo salário após o aumento: " + moeda.format(novoSalario));
        System.out.println("Aumento real (descontada a inflação de 3,8%): "
                + String.format(Locale.US, "%.1f", aumentoReal) + "% (" + moeda.format(valorAumentoReal) + ")");

        sc.close();
    }
}