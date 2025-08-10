package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.atm.CaixaEletronico;
import br.com.grdonda.poo.banco.model.ContaEspecial;
import br.com.grdonda.poo.banco.model.Pessoa;

public class TestarContaEspecial {

    public static void main(String[] args) {
        Pessoa titularSophia = new Pessoa();
        titularSophia.setNome("Sophia");
        titularSophia.setIdade(14);
        titularSophia.setCpf("123.456.789-00");

        ContaEspecial contaEspecialSophia = new ContaEspecial(titularSophia, 123, 456, 250);
        contaEspecialSophia.setChequeEspecial(1_000);
        contaEspecialSophia.depositar(1_000);
        contaEspecialSophia.sacar(1_500);

        CaixaEletronico caixaEletronico = new CaixaEletronico();
        caixaEletronico.imprimirSaldo(contaEspecialSophia);
    }
}
