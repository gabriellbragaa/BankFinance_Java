package fintrank;



import java.util.ArrayList;

public class FinTrackService {

    private ArrayList<Transacao> transacoes = new ArrayList<>();

    public void adicionarTransacao(String descricao, double valor, String tipo) {
        transacoes.add(new Transacao(descricao, valor, tipo));
    }

    public void listarTransacoes() {
        if (transacoes.isEmpty()) {
            System.out.println("Nenhuma transação cadastrada.");
            return;
        }

        for (int i = 0; i < transacoes.size(); i++) {
            System.out.println(i + " - " + transacoes.get(i));
        }
    }

    public double calcularSaldo() {
        double saldo = 0;

        for (Transacao t : transacoes) {
            if (t.getTipo().equalsIgnoreCase("receita")) {
                saldo += t.getValor();
            } else {
                saldo -= t.getValor();
            }
        }

        return saldo;
    }

    public void removerTransacao(int indice) {
        if (indice >= 0 && indice < transacoes.size()) {
            transacoes.remove(indice);
            System.out.println("Transação removida.");
        } else {
            System.out.println("Índice inválido.");
        }
    }
}