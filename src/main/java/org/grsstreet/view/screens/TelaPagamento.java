package org.grsstreet.view.screens;

import org.grsstreet.model.user.ClienteEntity;
import org.grsstreet.service.CarrinhoService;
import org.grsstreet.service.PagamentoService;
import org.grsstreet.view.ui.UITheme;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

/**
 * Tela de seleção e finalização do pagamento no GR's Street.
 */
public class TelaPagamento extends JFrame {

    private final ClienteEntity cliente;
    private final String tipoEnvio;
    private final double valorFrete;
    private final double valorBase;

    private JRadioButton rbPix, rbDebito, rbCredito;
    private JComboBox<String> comboParcelas;
    private JLabel lblValorFinal;
    private ButtonGroup grupoPagamento;
    private PagamentoService pagamentoService;

    public TelaPagamento(ClienteEntity cliente, String tipoEnvio, double valorFrete, double valorBase) {
        this.cliente = cliente;
        this.tipoEnvio = tipoEnvio;
        this.valorFrete = valorFrete;
        this.valorBase = valorBase;

        pagamentoService = new PagamentoService(valorBase, valorFrete);

        UITheme.configureFrame(this, "GR's Street — Pagamento");

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_PRIMARY);
        setContentPane(root);

        root.add(UITheme.createHeader("Pagamento"), BorderLayout.NORTH);

        // ─── Conteúdo centralizado ───────────────────────────────────
        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(UITheme.BG_PRIMARY);

        JPanel layout = new JPanel(new GridLayout(1, 2, 28, 0));
        layout.setOpaque(false);
        layout.setPreferredSize(new Dimension(860, 460));

        // ─── Coluna esquerda: forma de pagamento ─────────────────────
        JPanel cardLeft = UITheme.createCard();
        cardLeft.setLayout(new BoxLayout(cardLeft, BoxLayout.Y_AXIS));

        JLabel titleLeft = UITheme.createSectionTitle("Forma de Pagamento");
        titleLeft.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardLeft.add(titleLeft);
        cardLeft.add(Box.createVerticalStrut(20));

        grupoPagamento = new ButtonGroup();
        rbPix     = criarRadio("PIX",           "5% de desconto", grupoPagamento);
        rbDebito  = criarRadio("Débito",         "5% de desconto", grupoPagamento);
        rbCredito = criarRadio("Cartão de Crédito", "Parcelamento disponível", grupoPagamento);
        rbPix.setSelected(true);

        cardLeft.add(criarOpcaoPagamento(rbPix,     "💰", "PIX", "5% de desconto"));
        cardLeft.add(Box.createVerticalStrut(10));
        cardLeft.add(criarOpcaoPagamento(rbDebito,  "💳", "Débito", "5% de desconto"));
        cardLeft.add(Box.createVerticalStrut(10));
        cardLeft.add(criarOpcaoPagamento(rbCredito, "🏦", "Crédito", "Parcelamento em até 12x"));
        cardLeft.add(Box.createVerticalStrut(20));

        JLabel parcelasLabel = UITheme.createFieldLabel("PARCELAS");
        parcelasLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardLeft.add(parcelasLabel);
        cardLeft.add(Box.createVerticalStrut(6));

        comboParcelas = new JComboBox<>();
        comboParcelas.setBackground(UITheme.INPUT_BG);
        comboParcelas.setForeground(UITheme.TEXT_PRIMARY);
        comboParcelas.setFont(UITheme.FONT_BODY);
        comboParcelas.setMaximumSize(new Dimension(Short.MAX_VALUE, UITheme.INPUT_HEIGHT));
        comboParcelas.setAlignmentX(Component.LEFT_ALIGNMENT);
        comboParcelas.setVisible(false);
        cardLeft.add(comboParcelas);

        layout.add(cardLeft);

        // ─── Coluna direita: resumo ───────────────────────────────────
        JPanel cardRight = UITheme.createCard();
        cardRight.setLayout(new BoxLayout(cardRight, BoxLayout.Y_AXIS));

        JLabel titleRight = UITheme.createSectionTitle("Resumo do Pedido");
        titleRight.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardRight.add(titleRight);
        cardRight.add(Box.createVerticalStrut(20));

        addResumoLinha(cardRight, "Produtos", String.format("R$ %.2f", valorBase));
        addResumoLinha(cardRight, "Frete (" + tipoEnvio + ")", String.format("R$ %.2f", valorFrete));
        cardRight.add(Box.createVerticalStrut(14));
        cardRight.add(UITheme.createSeparator());
        cardRight.add(Box.createVerticalStrut(14));

        lblValorFinal = new JLabel("R$ 0,00");
        lblValorFinal.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblValorFinal.setForeground(UITheme.ACCENT);
        lblValorFinal.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardRight.add(UITheme.createFieldLabel("TOTAL A PAGAR"));
        cardRight.add(Box.createVerticalStrut(6));
        cardRight.add(lblValorFinal);
        cardRight.add(Box.createVerticalGlue());

        layout.add(cardRight);
        center.add(layout);
        root.add(center, BorderLayout.CENTER);

        // ─── Footer ──────────────────────────────────────────────────
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 16));
        footer.setBackground(UITheme.BG_HEADER);
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.BORDER_SUBTLE));

        JButton btnVoltar = UITheme.createSecondaryButton("← Voltar ao Menu");
        btnVoltar.setPreferredSize(new Dimension(190, UITheme.BTN_HEIGHT_SM));

        JButton btnFinalizar = UITheme.createPrimaryButton("Confirmar Pagamento");
        btnFinalizar.setPreferredSize(new Dimension(220, UITheme.BTN_HEIGHT_SM));

        footer.add(btnVoltar);
        footer.add(btnFinalizar);
        root.add(footer, BorderLayout.SOUTH);

        // ─── Listeners ───────────────────────────────────────────────
        rbPix.addActionListener(e -> { comboParcelas.setVisible(false); atualizarValor(1); });
        rbDebito.addActionListener(e -> { comboParcelas.setVisible(false); atualizarValor(1); });
        rbCredito.addActionListener(e -> {
            comboParcelas.setVisible(true);
            preencherParcelas();
            atualizarValor(1);
        });
        comboParcelas.addActionListener(e -> {
            if (rbCredito.isSelected()) atualizarValor(comboParcelas.getSelectedIndex() + 1);
        });

        btnVoltar.addActionListener(e -> {
            dispose();
            new TelaMenuPrincipal().setVisible(true);
        });

        btnFinalizar.addActionListener(e -> {
            if (!rbPix.isSelected() && !rbDebito.isSelected() && !rbCredito.isSelected()) {
                JOptionPane.showMessageDialog(this, "Selecione uma forma de pagamento.");
                return;
            }
            CarrinhoService cs = new CarrinhoService();
            boolean sucesso = cs.finalizarCompra(cliente);
            if (sucesso) {
                JOptionPane.showMessageDialog(this,
                        "✅ Compra realizada com sucesso!\nObrigado por comprar na GR's Street.",
                        "Pedido Confirmado", JOptionPane.INFORMATION_MESSAGE);
                dispose();
                new TelaMenuPrincipal().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao finalizar a compra. Tente novamente.",
                        "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        atualizarValor(1);
        setVisible(true);
    }

    private JRadioButton criarRadio(String text, String desc, ButtonGroup grupo) {
        JRadioButton rb = new JRadioButton(text);
        rb.setFont(UITheme.FONT_BODY_BOLD);
        rb.setForeground(UITheme.TEXT_PRIMARY);
        rb.setOpaque(false);
        grupo.add(rb);
        return rb;
    }

    private JPanel criarOpcaoPagamento(JRadioButton rb, String icon, String titulo, String desc) {
        JPanel p = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = rb.isSelected() ? new Color(40, 40, 20) : UITheme.BG_PRIMARY;
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                Color border = rb.isSelected() ? UITheme.ACCENT : UITheme.BORDER_SUBTLE;
                g2.setColor(border);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        p.setLayout(new BorderLayout(10, 0));
        p.setMaximumSize(new Dimension(Short.MAX_VALUE, 56));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        p.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel iconLabel = new JLabel(icon + " ");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        p.add(iconLabel, BorderLayout.WEST);

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(UITheme.FONT_BODY_BOLD);
        tituloLabel.setForeground(UITheme.TEXT_PRIMARY);

        JLabel descLabel = new JLabel(desc);
        descLabel.setFont(UITheme.FONT_SMALL);
        descLabel.setForeground(UITheme.SUCCESS);

        textPanel.add(tituloLabel);
        textPanel.add(descLabel);
        p.add(textPanel, BorderLayout.CENTER);
        p.add(rb, BorderLayout.EAST);

        p.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                rb.setSelected(true);
                rb.getActionListeners()[0].actionPerformed(null);
                p.repaint();
            }
        });
        rb.addChangeListener(e -> p.repaint());

        return p;
    }

    private void addResumoLinha(JPanel panel, String label, String valor) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Short.MAX_VALUE, 28));

        JLabel l = new JLabel(label);
        l.setFont(UITheme.FONT_BODY);
        l.setForeground(UITheme.TEXT_SECONDARY);

        JLabel v = new JLabel(valor);
        v.setFont(UITheme.FONT_BODY_BOLD);
        v.setForeground(UITheme.TEXT_PRIMARY);

        row.add(l, BorderLayout.WEST);
        row.add(v, BorderLayout.EAST);
        panel.add(row);
        panel.add(Box.createVerticalStrut(8));
    }

    private void preencherParcelas() {
        comboParcelas.removeAllItems();
        for (int i = 1; i <= 12; i++) {
            if (i == 1) comboParcelas.addItem("À vista");
            else if (i <= 3) comboParcelas.addItem(i + "x sem juros");
            else comboParcelas.addItem(i + "x com juros");
        }
        comboParcelas.setSelectedIndex(0);
    }

    private void atualizarValor(int parcelas) {
        DecimalFormat df = new DecimalFormat("#,##0.00");
        if (rbPix.isSelected() || rbDebito.isSelected()) {
            double v = pagamentoService.calcularValorComDesconto(-0.05);
            lblValorFinal.setText("R$ " + df.format(v));
        } else if (rbCredito.isSelected()) {
            double v = pagamentoService.calcularValorComJuros(parcelas);
            if (parcelas > 1) {
                lblValorFinal.setText("R$ " + df.format(v) + "  (" + parcelas + "x de R$ " + df.format(v / parcelas) + ")");
            } else {
                lblValorFinal.setText("R$ " + df.format(v));
            }
        }
    }
}
