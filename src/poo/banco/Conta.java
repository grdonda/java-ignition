package poo.banco;

public class Conta {
    // propriedades da conta
    public Pessoa titular;
    public int agencia;
    public int numero;
    public double saldo;

    public void depositar(double valor) {
        this.saldo += valor;
    }
}
