package sistemaBanco;
import java.util.ArrayList;

public class GerenciadorDeContas {
    private ArrayList<Conta> listaDeContas = new ArrayList<>();
    private int proximoNumeroConta = 101;

    public Conta criarConta(int tipo, String nomeCliente) {
        Conta conta = null;
        if (tipo == 1) {
            conta = new ContaCorrente(proximoNumeroConta++, nomeCliente);
        } else if (tipo == 2) {
            conta = new ContaPoupanca(proximoNumeroConta++, nomeCliente);
        }
        if (conta != null) {
            listaDeContas.add(conta);
        }
        return conta;
    }

    public Conta buscarConta(int numero) {
        for (Conta c : listaDeContas) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }

    public boolean depositar(int numeroConta, double valor) {
        Conta conta = buscarConta(numeroConta);
        if (conta != null && valor > 0) {
            conta.depositar(valor);
            return true;
        }
        return false;
    }

    public boolean sacar(int numeroConta, double valor) {
        Conta conta = buscarConta(numeroConta);
        if (conta != null && valor > 0) {
            return conta.sacar(valor);
        }
        return false;
    }

    public boolean transferir(int numeroOrigem, int numeroDestino, double valor) {
        Conta origem = buscarConta(numeroOrigem);
        Conta destino = buscarConta(numeroDestino);
        if (origem != null && destino != null && valor > 0) {
            return origem.transferir(valor, destino);
        }
        return false;
    }

    public ArrayList<Conta> listarContas() {
        return listaDeContas;
    }

    public double calcularTotalTributos() {
        double totalTributos = 0.0;
        for (Conta conta : listaDeContas) {
            if (conta instanceof ITributavel) {
                ITributavel tributavel = (ITributavel) conta;
                totalTributos += tributavel.calculaTributos();
            }
        }
        return totalTributos;
    }
}
