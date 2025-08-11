package br.com.grdonda.poo.testes;

import br.com.grdonda.poo.banco.abstratas.Pessoa;
import br.com.grdonda.poo.banco.factory.PessoaFactory;

public class TestarPessoa {
    public static void main(String[] args) {

        Pessoa pessoa = PessoaFactory.criarPessoa("31209924889", "Giovanni Donda", 41);
        Pessoa empresa = PessoaFactory.criarPessoa("14.767.266/0001-73", "Giovanni Donda", 2012);

        pessoa.mostrarDados();
        empresa.mostrarDados();
    }
}
