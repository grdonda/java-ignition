package br.com.grdonda.poo.banco.atm;

import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.exceptions.OperacoesException;
import br.com.grdonda.poo.banco.interfaces.DocumentoPagavel;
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

    public void imprimirDocumento(DocumentoPagavel documento, Conta conta) {

        Objects.requireNonNull(documento, "Documento não pode ser nulo!");

        System.out.println("\n\nDocumento");
        System.out.println("--------------------------------------");
        System.out.printf("Conta:       %s%n", tipoDaConta(conta));
        System.out.printf("Valor doc:   %.2f%n", documento.getValorTotal());
        System.out.printf("Pago:        %s%n", documento.estaPago());
    }

    public void pagar(DocumentoPagavel documento, Conta conta) throws IllegalStateException {
        if (documento.estaPago()) {
            throw new OperacoesException("Documento já está pago!");
        }
        conta.sacar(documento.getValorTotal());
        documento.quitarPagamento();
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

    public void estornar(DocumentoPagavel documento, Conta conta) {
        if (!documento.estaPago()) {
            throw new OperacoesException("Documento não está pago!");
        }
        conta.depositar(documento.getValorTotal());
    }
}
