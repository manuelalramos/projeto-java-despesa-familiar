package br.com.fiap.bean;
// RM 572956 Manuela de Lima Ramos
// RM 572258 Lena Haidar Halawi
// RM 569851 Lyvia Correa de Amorim
public class DespesaFamiliar {
    public double rendaFamiliar;
    public int numeroDeMoradores;
    public double gastoComLuz;
    public double gastoComAgua;
    public double gastoComInternet;
    public double valorMensalidadeDaAcademia;

    public double calcularTotalDeDespesas(){
        double mensalidade, contas, totalDespesas;
        mensalidade = valorMensalidadeDaAcademia * numeroDeMoradores;
        contas = gastoComInternet + gastoComAgua + gastoComLuz;
        totalDespesas = mensalidade + contas;
        return totalDespesas;
    }
    public double calcularRendaFamiliarLiquida(){
        return rendaFamiliar - calcularTotalDeDespesas();
    }
    }