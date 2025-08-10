package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.model.Conta;
import br.com.grdonda.poo.banco.model.ContaCorrente;
import br.com.grdonda.poo.banco.model.Pessoa;

public class TestarConta {

    public static void main(String[] args) {
        Pessoa titularGiovanni = new Pessoa();
        titularGiovanni.setNome("Giovanni");
        titularGiovanni.setIdade(30);
        titularGiovanni.setCpf("123.456.789-00");

        Conta contaGiovanni = new ContaCorrente(); // normal
        contaGiovanni.setTitular(titularGiovanni);
        contaGiovanni.setAgencia(1234);
        contaGiovanni.setNumero(56789);

        contaGiovanni.depositar(10_000);

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaGiovanni);
    }
}
