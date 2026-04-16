import java.awt.event.MouseEvent;
import java.util.Random;
import java.awt.event.MouseMotionAdapter;
import javax.swing.*;

public class BotaoFujao extends JFrame {
    // criando componentes
    private JButton botao;
    private JPanel painel;
    private Random random = new Random();

    //Constructor
    public BotaoFujao() {
        // titulo
        setTitle("Botão Fujao");
        // tamanho da tela
        setSize (600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //quando fechar a tela, fecha a aplicação
        // local de aparecimento
        setLocationRelativeTo(null);
        // criar painel
        painel = new JPanel(null);
        // add painel na tela
        add(painel);
        // cria botao
        botao = new JButton("Clique aqui!");
        // tamanho botao
        botao.setBounds(220, 150, 120, 40);
        // adiciona botao no painel
        painel.add(botao);
        // metodo de movimento do mouse
        painel.addMouseMotionListener(new MouseMotionAdapter() {
            // metodo chamado sempre que o mouse se move
            @Override
            public void mouseMoved(MouseEvent e) {
                fugirDoMouse(e);
            }
        });
        // torna  a tela visivel
        setVisible(true);
    }


    private void fugirDoMouse(MouseEvent e) {
        // Pega a posição do mouse
    int mouseX = e.getX();
    int mouseY = e.getY();
        // Pega a posição do botão
    int botaox = botao.getX();
    int botaoy = botao.gety();
        // Pega o tamanho do botão
    int botaoLargura = botao.getWidth();
    int botaoAltura = botao.getHeight();
        // calcular o centro do botao
    int centroBotaoX = botaox + botaoLargura / 2;
    int centroBotaoY = botaoy + botaoAltura / 2;
    
    // calculo da distancia teorema de pitagoras
    double distancia = Math.sqrt(
        Math.pow(mouseX - centroBotaoX, 2) +
        Math.pow(mouseY - centroBotaoY, 2)
    );
    // se mouse estiver perto (menos de 100 pixels) o botao se mexe
    if (distancia<100) {
        // Gerar nova posição X aleatoria dentro do painel
        int novoX = random.nextInt(
            Math.max(1,painel.getWidth() - botaoLargura)
        );
        // Gerar nova posição Y aleatoria dentro do painel
        int novoY = random.nextInt(
            Math.max(1,painel.getWidth() - botaoAltura)
        );
        // definir nova posicao do botao
        botao.setLocation(novoX, novoY);
    }
}
    public static void main(String[] args) throws Exception { // metodo
        //interface grafica para rodar a thread
        SwingUtilities.invokeLater(BotaoFujao:: new);
        }
    }
