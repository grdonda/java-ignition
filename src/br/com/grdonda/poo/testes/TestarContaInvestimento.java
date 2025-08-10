package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.model.ContaInvestimento;
import br.com.grdonda.poo.banco.model.Pessoa;

public class TestarContaInvestimento {

    public static void main(String[] args) {
        Pessoa titularDulce = new Pessoa();
        titularDulce.setNome("Dulce");
        titularDulce.setIdade(30);
        titularDulce.setCpf("123.456.789-00");

        ContaInvestimento contaInvestimento = new ContaInvestimento(titularDulce, 123, 456); // conta investimento
        contaInvestimento.depositar(100);
        contaInvestimento.creditarRendimentos(2.5);

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaInvestimento);
    }
}
