package br.com.grdonda.poo.banco.abstratas;

import br.com.grdonda.poo.banco.enums.ContaEnum;
import br.com.grdonda.poo.banco.model.Pessoa;

import java.util.Objects;

public abstract class Conta {

    private Pessoa titular;
    private int agencia;
    private int numero;
    private double saldo = 0;

    public Conta(Pessoa titular, int agencia, int numero) {
        Objects.requireNonNull(titular, ContaEnum.TITULAR_AUSENTE.getDescricao());

        this.verificarSeOValorEhZeroOuNegativo(agencia, ContaEnum.CONTA_AGENCIA_INEXISTENTE);
        this.verificarSeOValorEhZeroOuNegativo(numero, ContaEnum.CONTA_NUMERO_INEXISTENTE);

        this.titular = titular;
        this.agencia = agencia;
        this.numero = numero;
    }

    public Conta() {
    }

    public Pessoa getTitular() {
        return this.titular;
    }

    public void setTitular(Pessoa titular) {
        this.titular = titular;
    }

    public int getAgencia() {
        return this.agencia;
    }

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public double getSaldoDisponivel() {
        return getSaldo();
    }

    public void depositar(double valor) throws IllegalArgumentException {
        this.verificarSeOValorEhZeroOuNegativo(valor, ContaEnum.VALOR_NEGATIVO);
        this.saldo += valor;
    }

    public void sacar(double valor) throws IllegalArgumentException {
        this.verificarSeOValorEhZeroOuNegativo(valor, ContaEnum.VALOR_NEGATIVO);

        if (getSaldoDisponivel() - valor < 0) {
            throw new IllegalArgumentException(ContaEnum.SALDO_INSUFICIENTE.getDescricao());
        }

        this.saldo -= valor;
    }

    public void sacar(double valor, double taxa) throws IllegalArgumentException {
        this.sacar(valor + taxa);
    }

    private void verificarSeOValorEhZeroOuNegativo(double valor, ContaEnum mensagem) throws IllegalArgumentException {
        if (valor <= 0) {
            throw new IllegalArgumentException(mensagem.getDescricao());
        }
    }
}
