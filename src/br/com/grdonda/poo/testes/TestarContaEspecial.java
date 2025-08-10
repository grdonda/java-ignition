package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.ContaEspecial;
import br.com.grdonda.poo.banco.Pessoa;

public class TestarContaEspecial {

    public static void main(String[] args) {
        Pessoa titularSophia = new Pessoa();
        titularSophia.setNome("Sophia");
        titularSophia.setIdade(14);
        titularSophia.setCpf("123.456.789-00");

        ContaEspecial contaEspecialSophia = new ContaEspecial(titularSophia, 123, 456, 250);
        System.out.println("Conta especial criada: " + contaEspecialSophia);

        contaEspecialSophia.setChequeEspecial(1_000);
        System.out.println("Conta especial com cheque especial: " + contaEspecialSophia.getChequeEspecial());

        contaEspecialSophia.depositar(1_000);
        System.out.println("Conta especial com saldo: " +  contaEspecialSophia.getSaldo());

        System.out.println("Conta especial com limite total: " + contaEspecialSophia.getSaldoDisponivel());

        contaEspecialSophia.sacar(1_500);
        System.out.println("Saque de R$ 1.500, novo saldo" +  contaEspecialSophia.getSaldo());
        System.out.println("Conta especial com limite total: " + contaEspecialSophia.getSaldoDisponivel());
    }

}
