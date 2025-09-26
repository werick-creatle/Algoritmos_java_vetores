public class Main {
    public static void main(String[] args) {
        // Cria a janela principal do sistema
        JanelaBanco janela = new JanelaBanco();

        // Configurações da janela
        janela.setTitle("Sistema de Banco de Sangue - SUS");
        janela.setSize(600, 400);
        janela.setLocationRelativeTo(null); // Centraliza a janela na tela
        janela.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);

        // Torna a janela visível
        janela.setVisible(true);
    }
}
