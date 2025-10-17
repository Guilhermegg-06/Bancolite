package bancoolit;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(String titular, int numero, double saldoInicial) {
        super(titular, numero, saldoInicial);
    }

    @Override
    public void rendimento() {
        saldo += saldo * 0.05;
    }
}
