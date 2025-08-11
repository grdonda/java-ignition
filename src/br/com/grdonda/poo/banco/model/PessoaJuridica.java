package br.com.grdonda.poo.banco.model;

import br.com.grdonda.poo.banco.abstratas.Pessoa;

import java.time.LocalDateTime;

public class PessoaJuridica extends Pessoa {

    private int anoDeAbertura;

    public PessoaJuridica(String nome, String documento, int anoDeAbertura) {
        super(nome, documento);
        this.anoDeAbertura = anoDeAbertura;
    }

    public int getAnosDeFuncionamento() {
        return LocalDateTime.now().getYear() - anoDeAbertura;
    }

    public int getAnoDeAbertura() {
        return this.anoDeAbertura;
    }

    public void setAnosDeAbertura(int anoDeAbertura) {
        this.anoDeAbertura = anoDeAbertura;
    }

    @Override
    public void mostrarDados() {
        System.out.println("\n\nPessoa");
        System.out.println("--------------------------------------");
        System.out.printf("Empresa          %s%n", getNome());
        System.out.printf("CNPJ:            %s%n", getDocumento());
        System.out.printf("Ano de Abertura: %s%n", getAnoDeAbertura());
        System.out.printf("Anos ativa:      %s%n", getAnosDeFuncionamento());
    }
}
