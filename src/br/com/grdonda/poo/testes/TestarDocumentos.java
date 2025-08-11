package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.abstratas.Pessoa;
import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.factory.PessoaFactory;
import br.com.grdonda.poo.banco.model.Boleto;
import br.com.grdonda.poo.banco.model.ContaCorrente;
import br.com.grdonda.poo.banco.model.Holerite;

import java.math.BigDecimal;

public class TestarDocumentos {

    public static void main(String[] args) {

        CaixaEletronico caixaEletronico = new CaixaEletronico();

        Pessoa titular = PessoaFactory.criarPessoa("123.456.738-99", "Giovanni Donda", 41);

        ContaCorrente contaCorrente = new ContaCorrente(titular, 1234, 56789);
        contaCorrente.depositar(new BigDecimal("50000"));
        caixaEletronico.imprimirSaldo(contaCorrente);

        Boleto boleto = new Boleto(titular, BigDecimal.valueOf(500));
        boleto.imprimirDados();

        Holerite holerite = new Holerite(titular, contaCorrente, BigDecimal.valueOf(100), 170);
        holerite.imprimirDados();

        caixaEletronico.pagar(boleto, contaCorrente);
        caixaEletronico.pagar(holerite, contaCorrente);

        caixaEletronico.imprimirSaldo(contaCorrente);

        boleto.imprimirDados();
        holerite.imprimirDados();

        caixaEletronico.estornar(boleto, contaCorrente);
        caixaEletronico.imprimirSaldo(contaCorrente);
    }

}
