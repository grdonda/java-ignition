package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.abstratas.Conta;
import br.com.grdonda.poo.banco.model.ContaCorrente;
import br.com.grdonda.poo.banco.model.Pessoa;

public class TestarContaCorrente {

    public static void main(String[] args) {
        Pessoa titular = new Pessoa();
        titular.setNome("Giovanni");
        titular.setIdade(30);
        titular.setCpf("123.456.789-00");

        Conta contaCC = new ContaCorrente(); // normal
        contaCC.setTitular(titular);
        contaCC.setAgencia(1234);
        contaCC.setNumero(56789);

        contaCC.depositar(10_000);

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaCC);
    }
}
