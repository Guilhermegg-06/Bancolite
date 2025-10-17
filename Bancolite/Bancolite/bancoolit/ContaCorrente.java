package bancoolit;

public class ContaCorrente extends Conta implements Tributavel {

    public ContaCorrente(String titular, int numero, double saldoInicial) {
        super(titular, numero, saldoInicial);
    }

    @Override
    public void rendimento() {
        saldo += saldo * 0.01;
    }

    @Override
    public double calcularTributo() {
        return saldo * 0.02;
    }
}
