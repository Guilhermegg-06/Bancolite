package bancoolit;

public abstract class Conta {
    protected String titular;
    protected int numero;
    protected double saldo;

    public Conta(String titular, int numero, double saldoInicial) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente!");
        }
        saldo -= valor;
    }

    public void transferir(Conta destino, double valor) throws SaldoInsuficienteException {
        this.sacar(valor);
        destino.depositar(valor);
    }

    public abstract void rendimento();

    public double getSaldo() { return saldo; }
    public String getTitular() { return titular; }
    public int getNumero() { return numero; }
}
