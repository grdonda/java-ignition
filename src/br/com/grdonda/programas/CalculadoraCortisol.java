package br.com.grdonda.programas;

public class CalculadoraCortisol {

    public static void main(String[] args) {

        Double cortisolPadraoMinimo = 6.0;
        Double cortisolPadraoMaximo = 18.4;
        Double cortisolResultado = 1.2;

        boolean resultadoNormal = cortisolResultado >= cortisolPadraoMinimo
                && cortisolResultado <= cortisolPadraoMaximo;

        boolean resultadoAnormal = !resultadoNormal;

        boolean resultadoAnormalCalculado = cortisolResultado < cortisolPadraoMinimo
                || cortisolResultado > cortisolPadraoMaximo;

        System.out.println("Resultado do exame está normal: " + resultadoNormal);
        System.out.println("Resultado do exame está anormal: " + resultadoAnormal);
        System.out.println("Resultado anormal calculado: " + resultadoAnormalCalculado);

        // utilizando condicionais
        if (cortisolResultado >= cortisolPadraoMinimo && cortisolResultado <= cortisolPadraoMaximo) {
            System.out.println("Tudo normal!!!");
        } else if (cortisolResultado < cortisolPadraoMinimo) {
            System.out.println("ta baixo!!! ");
        } else {
            System.out.println("Ta alto!!");
        }

    }

}
