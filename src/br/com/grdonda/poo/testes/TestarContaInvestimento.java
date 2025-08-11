package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.abstratas.Pessoa;
import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.factory.PessoaFactory;
import br.com.grdonda.poo.banco.model.ContaInvestimento;

public class TestarContaInvestimento {

    public static void main(String[] args) {
        Pessoa titular = PessoaFactory.criarPessoa("123.456.78-99", "Donda", 41);

        ContaInvestimento contaInvestimento = new ContaInvestimento(titular, 123, 456);
        contaInvestimento.depositar(100);
        contaInvestimento.creditarRendimentos(2.5);

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaInvestimento);
    }
}
