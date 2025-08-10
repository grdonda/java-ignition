package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.model.ContaInvestimento;
import br.com.grdonda.poo.banco.model.Pessoa;

public class TestarContaInvestimento {

    public static void main(String[] args) {
        Pessoa titular = new Pessoa();
        titular.setNome("Dulce");
        titular.setIdade(30);
        titular.setCpf("123.456.789-00");

        ContaInvestimento contaInvestimento = new ContaInvestimento(titular, 123, 456);
        contaInvestimento.depositar(100);
        contaInvestimento.creditarRendimentos(2.5);

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaInvestimento);
    }
}
