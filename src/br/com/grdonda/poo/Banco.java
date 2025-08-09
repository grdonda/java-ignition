package br.com.grdonda.poo;

import br.com.grdonda.poo.banco.Conta;
import br.com.grdonda.poo.banco.ContaInvestimento;
import br.com.grdonda.poo.banco.Pessoa;

public class Banco {

    public static void main(String[] args) {

        Pessoa titularGiovanni = new Pessoa();
        titularGiovanni.setNome("Giovanni");
        titularGiovanni.setIdade(30);
        titularGiovanni.setCpf("123.456.789-00");

        Conta contaGiovanni = new Conta();
        contaGiovanni.setTitular(titularGiovanni);
        contaGiovanni.setAgencia(1234);
        contaGiovanni.setNumero(56789);

        contaGiovanni.depositar(10_000);

        Pessoa titularDulce = new Pessoa();
        titularDulce.setNome("Dulce");
        titularDulce.setIdade(30);
        titularDulce.setCpf("123.456.789-00");

        ContaInvestimento contaInvestimento = new ContaInvestimento(titularDulce, 123, 456);

        System.out.println("Conta de Giovanni:" + contaGiovanni.getTitular().getNome());
        System.out.println("Saldo: " + contaGiovanni.getSaldo());

        System.out.println("Conta de investimento: " + contaInvestimento.getTitular().getNome());
        System.out.println("Saldo investimento: " + contaInvestimento.getSaldo());
    }
}
