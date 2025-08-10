package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.model.Conta;
import br.com.grdonda.poo.banco.model.ContaCorrente;
import br.com.grdonda.poo.banco.model.ContaPoupanca;
import br.com.grdonda.poo.banco.model.Pessoa;

public class TestarContaPoupanca {

    public static void main(String[] args) {
        Pessoa titularGiovanni = new Pessoa();
        titularGiovanni.setNome("Giovanni Donda");
        titularGiovanni.setIdade(22);
        titularGiovanni.setCpf("123.456.789-00");

        Conta contaPP = new ContaPoupanca(); // normal
        contaPP.setTitular(titularGiovanni);
        contaPP.setAgencia(1234);
        contaPP.setNumero(56789);

        contaPP.depositar(1_000);

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaPP);
    }
}
