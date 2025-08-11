package br.com.grdonda.poo.banco.factory;

import br.com.grdonda.poo.banco.abstratas.Pessoa;
import br.com.grdonda.poo.banco.model.PessoaFisica;
import br.com.grdonda.poo.banco.model.PessoaJuridica;

public class PessoaFactory {

    public static Pessoa criarPessoa(String documento, String nome, int anos) {
        String docLimpo = documento.replaceAll("\\D", "");

        if (docLimpo.length() == 11) { // CPF
            return new PessoaFisica(nome, documento, anos);
        } else if (docLimpo.length() == 14) { // CNPJ
            return new PessoaJuridica(nome, documento, anos);
        } else {
            throw new IllegalArgumentException("Documento inválido: " + documento);
        }
    }
}
