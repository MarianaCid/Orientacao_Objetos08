package ContaBancaria;

public class Conta {
    protected int numero;
    protected double saldo;

    public Conta(int numero, double saldo) {
        this.numero = numero;
        this.saldo = saldo;
    }

    public void depositar(double valor){
        saldo += valor;
    }

    public double getSaldo() {
        return saldo;
    }
}
