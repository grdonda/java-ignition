package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.abstratas.Pessoa;
import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.factory.PessoaFactory;
import br.com.grdonda.poo.banco.model.ContaEspecial;

import java.math.BigDecimal;

public class TestarContaEspecial {

    public static void main(String[] args) {
        Pessoa titular = PessoaFactory.criarPessoa("123.456.738-99", "Giovanni Donda", 41);


        ContaEspecial contaEspecial = new ContaEspecial(titular, 123, 456, new BigDecimal("250"));
        contaEspecial.setChequeEspecial(new BigDecimal("1000"));
        contaEspecial.depositar(new BigDecimal("1000"));
        contaEspecial.sacar(new BigDecimal("2000"));

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaEspecial);
    }
}
