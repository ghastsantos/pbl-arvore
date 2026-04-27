import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.*;

public class VisualizadorArvore extends JFrame {

    private final BinarySearchTree arvore;
    private final PainelArvore painel;
    private final JTextField campoNickname;
    private final JTextField campoRanking;
    private final JLabel rotuloStatus;

    public VisualizadorArvore(BinarySearchTree arvore) {
        this.arvore = arvore;
        this.painel = new PainelArvore();
        this.campoNickname = new JTextField(14);
        this.campoRanking = new JTextField(6);
        this.rotuloStatus = new JLabel("Pronto.");

        setTitle("Visualizador de Arvore Binaria de Busca - Jogadores");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        controles.add(new JLabel("Nickname:"));
        controles.add(campoNickname);
        controles.add(new JLabel("Ranking:"));
        controles.add(campoRanking);

        JButton botaoInserir = new JButton("Inserir");
        JButton botaoBuscar = new JButton("Buscar");
        JButton botaoRemover = new JButton("Remover");
        JButton botaoCarregar = new JButton("Carregar CSV");

        botaoInserir.addActionListener(aoInserir());
        botaoBuscar.addActionListener(aoBuscar());
        botaoRemover.addActionListener(aoRemover());
        botaoCarregar.addActionListener(aoCarregar());

        controles.add(botaoInserir);
        controles.add(botaoBuscar);
        controles.add(botaoRemover);
        controles.add(botaoCarregar);

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        rodape.add(rotuloStatus);

        JScrollPane scroll = new JScrollPane(painel);
        scroll.getVerticalScrollBar().setUnitIncrement(20);
        scroll.getHorizontalScrollBar().setUnitIncrement(20);

        add(controles, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(rodape, BorderLayout.SOUTH);

        setSize(1400, 800);
        setLocationRelativeTo(null);
    }

    private ActionListener aoInserir() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nick = campoNickname.getText().trim();
                String rank = campoRanking.getText().trim();
                if (nick.isEmpty() || rank.isEmpty()) {
                    rotuloStatus.setText("Informe nickname e ranking.");
                    return;
                }
                try {
                    int ranking = Integer.parseInt(rank);
                    arvore.insert(new Player(nick, ranking));
                    rotuloStatus.setText("Inserido: " + nick + " (ranking " + ranking + ").");
                    campoNickname.setText("");
                    campoRanking.setText("");
                    atualizar();
                } catch (NumberFormatException ex) {
                    rotuloStatus.setText("Ranking invalido.");
                }
            }
        };
    }

    private ActionListener aoBuscar() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nick = campoNickname.getText().trim();
                if (nick.isEmpty()) {
                    rotuloStatus.setText("Informe um nickname.");
                    return;
                }
                if (arvore.search(nick)) {
                    rotuloStatus.setText("Encontrado: " + nick + " (destacado em amarelo na arvore).");
                } else {
                    rotuloStatus.setText("Nao encontrado: " + nick + ".");
                }
                atualizar();
            }
        };
    }

    private ActionListener aoRemover() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nick = campoNickname.getText().trim();
                if (nick.isEmpty()) {
                    rotuloStatus.setText("Informe um nickname.");
                    return;
                }
                Player removido = arvore.remove(nick);
                if (removido == null) {
                    rotuloStatus.setText("Nao encontrado para remover: " + nick + ".");
                } else {
                    rotuloStatus.setText("Removido: " + removido.getNickname() + " (ranking " + removido.getRanking() + ").");
                    campoNickname.setText("");
                    atualizar();
                }
            }
        };
    }

    private ActionListener aoCarregar() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser seletor = new JFileChooser(new File("src"));
                int resultado = seletor.showOpenDialog(VisualizadorArvore.this);
                if (resultado != JFileChooser.APPROVE_OPTION) {
                    return;
                }
                File arquivo = seletor.getSelectedFile();
                LeitorCsv leitor = new LeitorCsv();
                int total = leitor.carregarParaArvore(arquivo.getAbsolutePath(), arvore);
                if (total < 0) {
                    rotuloStatus.setText("Falha ao ler o CSV.");
                    return;
                }
                rotuloStatus.setText("Carregados " + total + " jogadores do CSV.");
                atualizar();
            }
        };
    }

    private void atualizar() {
        painel.revalidate();
        painel.repaint();
    }

    private class PainelArvore extends JPanel {

        private static final int raio = 30;
        private static final int espacamentoVertical = 130;
        private static final int margemSuperior = 60;
        private static final int margemLateral = 80;
        private static final int larguraNoMinima = 90;

        public PainelArvore() {
            setBackground(Color.WHITE);
        }

        public Dimension getPreferredSize() {
            int altura = alturaArvore(arvore.getRoot());
            if (altura == 0) {
                return new Dimension(900, 500);
            }
            int folhasMax = (int) Math.pow(2, altura - 1);
            int largura = folhasMax * larguraNoMinima + margemLateral * 2;
            int alturaCanvas = altura * espacamentoVertical + margemSuperior * 2;
            if (largura < 900) {
                largura = 900;
            }
            if (alturaCanvas < 500) {
                alturaCanvas = 500;
            }
            return new Dimension(largura, alturaCanvas);
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);

            Node raiz = arvore.getRoot();
            if (raiz == null) {
                g2.setColor(new Color(120, 120, 120));
                g2.setFont(new Font("SansSerif", Font.ITALIC, 18));
                g2.drawString("Arvore vazia.", 30, 50);
                return;
            }

            Dimension tamanho = getPreferredSize();
            int altura = alturaArvore(raiz);
            double offsetInicial = (tamanho.width - margemLateral * 2) / 4.0;
            if (altura <= 1) {
                offsetInicial = larguraNoMinima;
            }
            desenharNo(g2, raiz, tamanho.width / 2.0, margemSuperior, offsetInicial);
        }

        private void desenharNo(Graphics2D g2, Node no, double x, double y, double offsetX) {
            if (no == null) {
                return;
            }

            g2.setStroke(new BasicStroke(1f));
            g2.setColor(new Color(60, 60, 60));

            if (no.left != null) {
                double novoX = x - offsetX;
                double novoY = y + espacamentoVertical;
                g2.drawLine((int) x, (int) (y + raio), (int) novoX, (int) (novoY - raio));
                desenharNo(g2, no.left, novoX, novoY, offsetX / 2.0);
            }

            if (no.right != null) {
                double novoX = x + offsetX;
                double novoY = y + espacamentoVertical;
                g2.drawLine((int) x, (int) (y + raio), (int) novoX, (int) (novoY - raio));
                desenharNo(g2, no.right, novoX, novoY, offsetX / 2.0);
            }

            int diametro = raio * 2;
            int xCirc = (int) (x - raio);
            int yCirc = (int) (y - raio);

            boolean ehDestaque = (no == arvore.getDestacado());

            Color corTopo;
            Color corBase;
            Color corBorda;
            if (ehDestaque) {
                corTopo = new Color(255, 235, 130);
                corBase = new Color(255, 193, 7);
                corBorda = new Color(191, 130, 0);
            } else {
                corTopo = new Color(187, 222, 251);
                corBase = new Color(100, 181, 246);
                corBorda = new Color(25, 118, 210);
            }

            GradientPaint gradiente = new GradientPaint(xCirc, yCirc, corTopo, xCirc, yCirc + diametro, corBase);
            g2.setPaint(gradiente);
            g2.fillOval(xCirc, yCirc, diametro, diametro);
            g2.setColor(corBorda);
            g2.setStroke(new BasicStroke(ehDestaque ? 2f : 1f));
            g2.drawOval(xCirc, yCirc, diametro, diametro);

            String texto = no.player.getNickname();
            g2.setColor(new Color(20, 20, 20));
            g2.setFont(new Font("SansSerif", Font.BOLD, 11));
            FontMetrics fm = g2.getFontMetrics();
            int larguraTexto = fm.stringWidth(texto);
            int alturaTexto = fm.getAscent();

            while (larguraTexto > diametro - 6 && g2.getFont().getSize() > 8) {
                g2.setFont(g2.getFont().deriveFont((float) (g2.getFont().getSize() - 1)));
                fm = g2.getFontMetrics();
                larguraTexto = fm.stringWidth(texto);
                alturaTexto = fm.getAscent();
            }

            g2.drawString(texto, (int) (x - larguraTexto / 2.0), (int) (y + alturaTexto / 2.0 - 2));
        }

        private int alturaArvore(Node no) {
            if (no == null) {
                return 0;
            }
            int esquerda = alturaArvore(no.left);
            int direita = alturaArvore(no.right);
            if (esquerda > direita) {
                return 1 + esquerda;
            }
            return 1 + direita;
        }
    }
}
