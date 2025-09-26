public class MeuIphone {
    public static void main(String[] args) {
        // Criando uma instância do Iphone
        Iphone meuIphone = new Iphone();

        System.out.println("--- Testando Reprodutor Musical ---");
        meuIphone.selecionarMusica("Stairway to Heaven - Led Zeppelin");
        meuIphone.tocar();
        meuIphone.pausar();
        System.out.println();

        System.out.println("--- Testando Aparelho Telefônico ---");
        meuIphone.ligar("99999-8888");
        meuIphone.atender();
        meuIphone.iniciarCorreioVoz();
        System.out.println();
        
        System.out.println("--- Testando Navegador na Internet ---");
        meuIphone.exibirPagina("https://www.google.com");
        meuIphone.adicionarNovaAba();
        meuIphone.atualizarPagina();
        System.out.println();
    }
}