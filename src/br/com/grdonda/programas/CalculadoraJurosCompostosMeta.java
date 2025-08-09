package br.com.grdonda.programas;

public class CalculadoraJurosCompostosMeta {

    public static void main(String[] args) {

        double valorAcumulado = 10_000;
        double taxaJurosMensal = 0.8;
        double valorMeta = 20_000;
        int mes = 0;

        while (valorAcumulado < valorMeta) {
            mes++;
            System.out.print("Mes: " + mes);

            valorAcumulado += valorAcumulado * taxaJurosMensal / 100;
            System.out.println("\t acumulado: " + valorAcumulado);

        }
    }

}
