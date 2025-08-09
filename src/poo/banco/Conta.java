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
}
