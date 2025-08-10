package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.model.Boleto;
import br.com.grdonda.poo.banco.model.ContaCorrente;
import br.com.grdonda.poo.banco.model.Holerite;
import br.com.grdonda.poo.banco.model.Pessoa;

public class TestarDocumentos {

    public static void main(String[] args) {

        CaixaEletronico caixaEletronico = new CaixaEletronico();

        Pessoa titular = new Pessoa();
        titular.setNome("Donda");

        ContaCorrente contaCorrente = new ContaCorrente();
        contaCorrente.setTitular(titular);
        contaCorrente.depositar(50_000);
        caixaEletronico.imprimirSaldo(contaCorrente);

        Boleto boleto = new Boleto(titular,500);
        caixaEletronico.imprimirDocumento(boleto, contaCorrente);

        Holerite holerite = new Holerite(titular, contaCorrente, 100,170);
        caixaEletronico.imprimirDocumento(holerite, contaCorrente);

        caixaEletronico.pagar(boleto, contaCorrente);
        caixaEletronico.pagar(holerite, contaCorrente);

        caixaEletronico.imprimirSaldo(contaCorrente);

        caixaEletronico.estornar(boleto, contaCorrente);
        caixaEletronico.imprimirSaldo(contaCorrente);
    }

}
