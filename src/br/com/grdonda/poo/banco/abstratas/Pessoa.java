package br.com.grdonda.poo.banco.abstratas;

import br.com.grdonda.poo.banco.enums.PessoaEnum;

public abstract class Pessoa {

    private String nome;
    private String documento;
    private PessoaEnum pessoaEnum;

    public Pessoa(String nome, String documento) {
        this.nome = nome;
        this.documento = documento;
    }

    public Pessoa() {
    }

    public abstract void mostrarDados();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public PessoaEnum getPessoaEnum() {
        return pessoaEnum;
    }

    public void setPessoaEnum(PessoaEnum pessoaEnum) {
        this.pessoaEnum = pessoaEnum;
    }

}
