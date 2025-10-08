package sistemaBanco;
import java.util.Scanner;

public class Menu {
    private GerenciadorDeContas gerenciador;
    private Scanner scanner;

    public Menu(GerenciadorDeContas gerenciador) {
        this.gerenciador = gerenciador;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean executando = true;
        while (executando) {
            exibirMenu();
            int opcao = lerInteiro();
            switch (opcao) {
                case 1:
                    criarConta();
                    break;
                case 2:
                    realizarDeposito();
                    break;
                case 3:
                    realizarSaque();
                    break;
                case 4:
                    realizarTransferencia();
                    break;
                case 5:
                    listarContas();
                    break;
                case 6:
                    calcularTotalTributos();
                    break;
                case 7:
                    executando = false;
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
        scanner.close();
    }

    private void exibirMenu() {
        System.out.println("\n=== Pandarallel Bank ===");
        System.out.println("1. Criar Conta");
        System.out.println("2. Realizar Depósito");
        System.out.println("3. Realizar Saque");
        System.out.println("4. Realizar Transferência");
        System.out.println("5. Listar Contas");
        System.out.println("6. Calcular Total de Tributos");
        System.out.println("7. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private int lerInteiro() {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Entrada inválida. Digite um número inteiro: ");
        }
        return scanner.nextInt();
    }

    private double lerDouble() {
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Entrada inválida. Digite um número válido: ");
        }
        return scanner.nextDouble();
    }

    private void criarConta() {
        scanner.nextLine();
        System.out.print("Nome do cliente: ");
        String nome = scanner.nextLine();

        System.out.println("Tipo de conta:");
        System.out.println("1. Conta Corrente");
        System.out.println("2. Conta Poupança");
        System.out.print("Escolha o tipo: ");
        int tipo = lerInteiro();

        Conta conta = gerenciador.criarConta(tipo, nome);
        if (conta != null) {
            System.out.println("Conta criada com sucesso! Número da conta: " + conta.getNumero());
        } else {
            System.out.println("Tipo de conta inválido.");
        }
    }

    private void realizarDeposito() {
        System.out.print("Número da conta: ");
        int numero = lerInteiro();
        System.out.print("Valor a depositar: ");
        double valor = lerDouble();

        boolean sucesso = gerenciador.depositar(numero, valor);
        if (sucesso) {
            System.out.println("Depósito realizado com sucesso.");
        } else {
            System.out.println("Conta não encontrada ou valor inválido.");
        }
    }

    private void realizarSaque() {
        System.out.print("Número da conta: ");
        int numero = lerInteiro();
        System.out.print("Valor a sacar: ");
        double valor = lerDouble();

        boolean sucesso = gerenciador.sacar(numero, valor);
        if (sucesso) {
            System.out.println("Saque realizado com sucesso.");
        } else {
            System.out.println("Conta não encontrada, saldo insuficiente ou valor inválido.");
        }
    }

    private void realizarTransferencia() {
        System.out.print("Número da conta de origem: ");
        int origemNum = lerInteiro();
        System.out.print("Número da conta de destino: ");
        int destinoNum = lerInteiro();
        System.out.print("Valor a transferir: ");
        double valor = lerDouble();

        boolean sucesso = gerenciador.transferir(origemNum, destinoNum, valor);
        if (sucesso) {
            System.out.println("Transferência realizada com sucesso.");
        } else {
            System.out.println("Conta(s) não encontrada(s), saldo insuficiente ou valor inválido.");
        }
    }

    private void listarContas() {
        var contas = gerenciador.listarContas();
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }
        System.out.println("\nLista de Contas:");
        for (Conta c : contas) {
            System.out.printf("Número: %d | Cliente: %s | Saldo: R$ %.2f | Tipo: %s\n",
                    c.getNumero(), c.getCliente(), c.getSaldo(), c.getTipoConta());
        }
    }

    private void calcularTotalTributos() {
        double totalTributos = gerenciador.calcularTotalTributos();
        System.out.println("\n========================================");
        System.out.printf("Total de tributos a recolher: R$ %.2f\n", totalTributos);
        System.out.println("========================================");
    }
}
