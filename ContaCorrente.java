package sistemaBanco;

public class ContaCorrente extends Conta implements ITributavel {

    public ContaCorrente(int numero, String cliente) {
        super(numero, cliente);
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) return false;
        double taxa = valor * 0.05;
        double total = valor + taxa;
        if (saldo >= total) {
            saldo -= total;
            return true;
        }
        return false;
    }

    @Override
    public boolean transferir(double valor, Conta destino) {
        if (valor <= 0) return false;
        if (this.sacar(valor)) {
            destino.depositar(valor);
            return true;
        }
        return false;
    }

    @Override
    public double calculaTributos() {
        return saldo * 0.01;
    }

    @Override
    public String getTipoConta() {
        return "Corrente";
    }
}
