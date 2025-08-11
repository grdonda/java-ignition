package br.com.grdonda.poo.banco.model;

import br.com.grdonda.poo.banco.abstratas.Pessoa;

public class PessoaFisica extends Pessoa {

    private int idade;

    public PessoaFisica(String nome, String documento, int idade) {
        super(nome, documento);
        this.idade = idade;
    }

    @Override
    public void mostrarDados() {
        System.out.println("\n\nPessoa");
        System.out.println("--------------------------------------");
        System.out.printf("Nome     %s%n", getNome());
        System.out.printf("CPF:     %s%n", getDocumento());
        System.out.printf("Idade:   %s%n", getIdade());
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
