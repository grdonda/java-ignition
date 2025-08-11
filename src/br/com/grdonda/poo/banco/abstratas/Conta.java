package br.com.grdonda.poo.banco.abstratas;

import br.com.grdonda.poo.banco.enums.ContaEnum;
import br.com.grdonda.poo.banco.exceptions.SaldoInsuficienteException;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class Conta {

    private Pessoa titular;
    private int agencia;
    private int numero;
    private BigDecimal saldo = BigDecimal.ZERO;

    public Conta(Pessoa titular, int agencia, int numero) {
        Objects.requireNonNull(titular, ContaEnum.TITULAR_AUSENTE.getDescricao());

        this.verificarSeOValorEhZeroOuNegativo(new BigDecimal(agencia), ContaEnum.CONTA_AGENCIA_INEXISTENTE);
        this.verificarSeOValorEhZeroOuNegativo(new BigDecimal(numero), ContaEnum.CONTA_NUMERO_INEXISTENTE);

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

    public BigDecimal getSaldo() {
        return this.saldo;
    }

    public BigDecimal getSaldoDisponivel() {
        return getSaldo();
    }

    public void depositar(BigDecimal valor) {
        this.verificarSeOValorEhZeroOuNegativo(valor, ContaEnum.VALOR_NEGATIVO);
        this.saldo = this.saldo.add(valor);
    }

    public void sacar(BigDecimal valor) {
        this.verificarSeOValorEhZeroOuNegativo(valor, ContaEnum.VALOR_NEGATIVO);

        if (getSaldoDisponivel().subtract(valor).compareTo(BigDecimal.ZERO) < 0) {
            throw new SaldoInsuficienteException(ContaEnum.SALDO_INSUFICIENTE.getDescricao());
        }

        this.saldo = this.saldo.subtract(valor);
    }

    public void sacar(BigDecimal valor, BigDecimal taxa) {
        this.sacar(valor.add(taxa));
    }

    private void verificarSeOValorEhZeroOuNegativo(BigDecimal valor, ContaEnum mensagem) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new SaldoInsuficienteException(mensagem.getDescricao());
        }
    }
}
