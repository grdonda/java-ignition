package br.com.grdonda.poo.banco.atm;

import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.model.ContaEspecial;
import br.com.grdonda.poo.banco.model.ContaInvestimento;

import java.util.Objects;

public class CaixaEletronico {

    public void imprimirSaldo(Conta conta) {

        Objects.requireNonNull(conta, "A conta não pode ser nula!");

        System.out.println("\n\nConta");
        System.out.println("--------------------------------------");
        System.out.printf("Tipo:        %s%n", tipoDaConta(conta));
        System.out.printf("Agência:     %d%n", conta.getAgencia());
        System.out.printf("Número:      %d%n", conta.getNumero());
        System.out.printf("Saldo:       %.2f%n", conta.getSaldo());
        System.out.printf("Saldo+Limit: %.2f%n", conta.getSaldoDisponivel());
    }

    private String tipoDaConta(Conta conta) {
        if (conta instanceof ContaEspecial) {
            return "Conta especial";
        }
        if (conta instanceof ContaInvestimento) {
            return "Conta de investimento";
        }
        return "Conta padrão";
    }
}
