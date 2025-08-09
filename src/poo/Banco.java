package poo;

import poo.banco.Conta;

public class Banco {

    public static void main(String[] args) {
        Conta contaGiovanni = new Conta();
        contaGiovanni.nomeTitular = "Giovanni";
        contaGiovanni.agencia = 1234;
        contaGiovanni.numero = 56789;
        contaGiovanni.saldo = 1000.0;

        Conta suaConta = new Conta();
        suaConta.nomeTitular = "Cliente Exemplo";
        suaConta.agencia = 4321;
        suaConta.numero = 98765;
        suaConta.saldo = 500.0;

        System.out.println("Conta de Giovanni:" + contaGiovanni);
        System.out.println("Conta de Cliente Exemplo:" + suaConta);
    }
}
