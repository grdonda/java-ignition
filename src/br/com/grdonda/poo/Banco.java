package br.com.grdonda.poo;

import br.com.grdonda.poo.banco.Conta;
import br.com.grdonda.poo.banco.Pessoa;

public class Banco {

    public static void main(String args[]) {

        Pessoa titularGiovanni = new Pessoa();
        titularGiovanni.nome = "Giovanni";
        titularGiovanni.idade = 30;
        titularGiovanni.cpf = "123.456.789-00";

        Conta contaGiovanni = new Conta();
        contaGiovanni.setTitular(titularGiovanni);
        contaGiovanni.setAgencia(1234);
        contaGiovanni.setNumero(56789);

        contaGiovanni.depositar(10_000);

        System.out.println("Conta de Giovanni:" + contaGiovanni.getTitular().nome);
        System.out.println("Saldo: " + contaGiovanni.getSaldo());
    }
}
