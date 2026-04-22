package br.com.fiap.main;
// RM 572956 Manuela de Lima Ramos
// RM 572258 Lena Haidar Halawi
// RM 569851 Lyvia Correa de Amorim
import br.com.fiap.bean.DespesaFamiliar;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DespesaFamiliar despesa = new DespesaFamiliar();
        Scanner ajuda = new Scanner(System.in);
        try {
            System.out.printf("Digite sua renda familiar: ");
            despesa.rendaFamiliar = ajuda.nextDouble();
            System.out.printf("Digite o número de moradores: ");
            despesa.numeroDeMoradores = ajuda.nextInt();
            System.out.printf("Digite o total do seu gasto com a luz: ");
            despesa.gastoComLuz = ajuda.nextDouble();
            System.out.printf("Digite o total do seu gasto com água: ");
            despesa.gastoComAgua = ajuda.nextDouble();
            System.out.printf("Digite o total do seu gasto com a internet: ");
            despesa.gastoComInternet = ajuda.nextDouble();
            System.out.printf("Digite o valor da mensalidade da academia: ");
            despesa.valorMensalidadeDaAcademia = ajuda.nextDouble();
            double totalDeDespesas =  despesa.calcularTotalDeDespesas();
            double rendaLiquida = despesa.calcularRendaFamiliarLiquida();
            System.out.printf("Renda Familiar: %.3f\nTotal de Despesas: %.3f\nRenda Familiar Líquida: %.3f\n", despesa.rendaFamiliar, totalDeDespesas, rendaLiquida);
        } catch (Exception e) {
            System.out.printf("Formato incorreto. Tente novamente.");
        }
    }
}

