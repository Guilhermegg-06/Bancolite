package bancoolit;

import java.util.ArrayList;

public class Banco {
    private ArrayList<Conta> contas = new ArrayList<>();

    public void adicionarConta(Conta c) {
        contas.add(c);
    }

    public Conta buscarConta(int numero) throws Exception {
        for (Conta c : contas) {
            if (c.getNumero() == numero) return c;
        }
        throw new Exception("Conta não encontrada!");
    }

    public ArrayList<Conta> listarContas() {
        return contas;
    }
}
