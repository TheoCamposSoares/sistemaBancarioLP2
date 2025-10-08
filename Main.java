package sistemaBanco;

public class Main {
    public static void main(String[] args) {
        GerenciadorDeContas gerenciador = new GerenciadorDeContas();
        Menu menu = new Menu(gerenciador);
        menu.iniciar();
    }
}
