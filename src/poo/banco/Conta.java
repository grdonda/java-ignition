package poo.banco;

public class Conta {
    // propriedades da conta
    public Pessoa titular;
    public int agencia;
    public int numero;
    public double saldo;

    public void depositar(double valor) throws IllegalArgumentException {
        this.verificarSeOValorEhZeroOuNegativo(valor);
        this.saldo += valor;
    }

    public void sacar(double valor) throws IllegalArgumentException {
        this.verificarSeOValorEhZeroOuNegativo(valor);

        if (this.saldo - valor < 0) {
            throw new IllegalArgumentException("Saldo insuficiente para saque!");
        }

        this.saldo -= valor;
    }

    public void sacar(double valor, double taxa) throws IllegalArgumentException {
        this.sacar(valor + taxa);
    }

    private void verificarSeOValorEhZeroOuNegativo(double valor) throws IllegalArgumentException {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor não pode ser negativo ou zero!");
        }
    }
}
