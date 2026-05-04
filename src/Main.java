public class Main {
    public static void main(String[] args) {
        iPhone meuIphone = new iPhone();

        meuIphone.selecionarMusica("Buzzcut Season - Lord");
        meuIphone.tocar();
        meuIphone.pausar();

        meuIphone.ligar("+55 47 99999-0000");
        meuIphone.atender();
        meuIphone.iniciarCorreioVoz();

        meuIphone.exibirPagina("https://www.apple.com");
        meuIphone.adicionarNovaAba();
        meuIphone.atualizarPagina();
    }
}