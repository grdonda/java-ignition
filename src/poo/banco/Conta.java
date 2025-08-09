package poo.banco;

public class Conta {
    // propriedades da conta
    public Pessoa titular;
    public int agencia;
    public int numero;
    public double saldo;

    public void depositar(double valor) throws IllegalArgumentException {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de depósito não pode ser negativo ou zero!");
        }
        this.saldo += valor;
    }

    public void sacar(double valor) throws IllegalArgumentException {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de saque não pode ser negativo ou zero!");
        }
        if (this.saldo - valor < 0) {
            throw new IllegalArgumentException("Saldo insuficiente para saque!");
        }
        this.saldo -= valor;
    }

    public void sacar(double valor, double taxa) throws IllegalArgumentException {
        if (valor <= 0 || taxa < 0) {
            throw new IllegalArgumentException("Valor de saque ou taxa não pode ser negativo ou zero!");
        }
        double valorTotal = valor + taxa;
        if (this.saldo - valorTotal < 0) {
            throw new IllegalArgumentException("Saldo insuficiente para saque com taxa!");
        }
        this.saldo -= valorTotal;
    }
}
