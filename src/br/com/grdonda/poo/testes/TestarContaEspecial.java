package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.model.ContaEspecial;
import br.com.grdonda.poo.banco.model.Pessoa;

public class TestarContaEspecial {

    public static void main(String[] args) {
        Pessoa titular = new Pessoa();
        titular.setNome("Sophia");
        titular.setIdade(14);
        titular.setCpf("123.456.789-00");

        ContaEspecial contaEspecial = new ContaEspecial(titular, 123, 456, 250);
        contaEspecial.setChequeEspecial(1_000);
        contaEspecial.depositar(1_000);
        contaEspecial.sacar(1_500);

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaEspecial);
    }
}
