package poo;

import poo.banco.Conta;
import poo.banco.Pessoa;

public class Banco {

    public static void main(String args[]) {

        Pessoa titularGiovanni = new Pessoa();
        titularGiovanni.nome = "Giovanni";
        titularGiovanni.idade = 30;
        titularGiovanni.cpf = "123.456.789-00";

        Conta contaGiovanni = new Conta();
        contaGiovanni.titular = titularGiovanni;
        contaGiovanni.agencia = 1234;
        contaGiovanni.numero = 56789;
        contaGiovanni.saldo = 1000.0;

        contaGiovanni.depositar(10_000);

        contaGiovanni.saldo = 0; // xiii, ferrou o esquema aqui !!!

        System.out.println("Conta de Giovanni:" + contaGiovanni.titular.nome);
        System.out.println("Saldo: " + contaGiovanni.saldo);
    }
}
