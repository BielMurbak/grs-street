package org.grsstreet.view.screens;

import org.grsstreet.model.address.EnderecoEntity;
import org.grsstreet.model.user.ClienteEntity;
import org.grsstreet.view.ui.UITheme;

import javax.swing.*;
import java.awt.*;

/**
 * Tela de seleção do método de envio no fluxo de checkout do GR's Street.
 */
public class TelaEnvio extends JFrame {

    private final ClienteEntity cliente;
    private final double valorCarrinhoComDesconto;

    private JRadioButton rbRetirada, rbFreteNormal, rbFreteExpresso;

    public TelaEnvio(ClienteEntity cliente, double valorCarrinhoComDesconto) {
        this.cliente = cliente;
        this.valorCarrinhoComDesconto = valorCarrinhoComDesconto;

        UITheme.configureFrame(this, "GR's Street — Entrega");

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_PRIMARY);
        setContentPane(root);

        // ─── Header ─────────────────────────────────────────────────
        root.add(UITheme.createHeader("Método de Entrega"), BorderLayout.NORTH);

        // ─── Indicador de progresso ──────────────────────────────────
        root.add(criarProgressBar(2), BorderLayout.CENTER);

        // ─── Footer com botões ───────────────────────────────────────
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 16));
        footer.setBackground(UITheme.BG_HEADER);
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.BORDER_SUBTLE));

        JButton btnVoltar = UITheme.createSecondaryButton("← Voltar ao Menu");
        btnVoltar.setPreferredSize(new Dimension(190, UITheme.BTN_HEIGHT_SM));

        JButton btnContinuar = UITheme.createPrimaryButton("Continuar →");
        btnContinuar.setPreferredSize(new Dimension(190, UITheme.BTN_HEIGHT_SM));

        footer.add(btnVoltar);
        footer.add(btnContinuar);
        root.add(footer, BorderLayout.SOUTH);

        // ─── Ações ───────────────────────────────────────────────────
        btnVoltar.addActionListener(e -> {
            dispose();
            new TelaMenuPrincipal().setVisible(true);
        });

        btnContinuar.addActionListener(e -> {
            String tipoEnvio;
            double valorFrete;

            if (rbRetirada.isSelected()) {
                tipoEnvio = "Retirada";
                valorFrete = 0;
            } else if (rbFreteNormal.isSelected()) {
                tipoEnvio = "Frete Normal";
                valorFrete = 15;
            } else {
                tipoEnvio = "Frete Expresso";
                valorFrete = 30;
            }

            dispose();
            new TelaPagamento(cliente, tipoEnvio, valorFrete, valorCarrinhoComDesconto).setVisible(true);
        });

        setVisible(true);
    }

    private JPanel criarProgressBar(int etapaAtual) {
        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(UITheme.BG_PRIMARY);

        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setOpaque(false);
        inner.setPreferredSize(new Dimension(600, 460));

        // ─── Etapas ───────────────────────────────────────────────────
        JPanel steps = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        steps.setOpaque(false);
        steps.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] etapas = {"Carrinho", "Entrega", "Pagamento"};
        for (int i = 0; i < etapas.length; i++) {
            Color bgColor = (i + 1 <= etapaAtual) ? UITheme.ACCENT : UITheme.BORDER_ACCENT;
            Color fgColor = (i + 1 <= etapaAtual) ? UITheme.BG_PRIMARY : UITheme.TEXT_MUTED;

            JLabel step = new JLabel(" " + etapas[i] + " ");
            step.setFont(UITheme.FONT_LABEL);
            step.setBackground(bgColor);
            step.setForeground(fgColor);
            step.setOpaque(true);
            step.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
            steps.add(step);

            if (i < etapas.length - 1) {
                JLabel sep = new JLabel("›");
                sep.setFont(UITheme.FONT_BODY);
                sep.setForeground(UITheme.TEXT_MUTED);
                steps.add(sep);
            }
        }

        inner.add(steps);
        inner.add(Box.createVerticalStrut(28));

        // ─── Endereço ─────────────────────────────────────────────────
        JLabel endTitle = UITheme.createSectionTitle("Endereço de Entrega");
        endTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(endTitle);
        inner.add(Box.createVerticalStrut(10));

        EnderecoEntity end = cliente.getEnderecoEntity();
        String endStr = end.getRua() + " — " + end.getBairro() + ", "
                + end.getMunicipio() + " / " + end.getEstado()
                + "  · CEP: " + end.getCep();
        JLabel endLabel = new JLabel(endStr);
        endLabel.setFont(UITheme.FONT_BODY);
        endLabel.setForeground(UITheme.TEXT_SECONDARY);
        endLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(endLabel);

        inner.add(Box.createVerticalStrut(30));

        // ─── Opções ───────────────────────────────────────────────────
        JLabel opTitle = UITheme.createSectionTitle("Escolha o Frete");
        opTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        inner.add(opTitle);
        inner.add(Box.createVerticalStrut(16));

        ButtonGroup grupo = new ButtonGroup();

        rbRetirada    = criarRadio("📍  Retirada na loja", "Grátis · Disponível imediatamente", grupo);
        rbFreteNormal = criarRadio("📦  Frete Normal",     "R$ 15,00 · 5 dias úteis", grupo);
        rbFreteExpresso = criarRadio("⚡  Frete Expresso", "R$ 30,00 · 2 dias úteis", grupo);
        rbFreteNormal.setSelected(true);

        inner.add(criarOpcaoEnvio(rbRetirada,     "Grátis",   "Imediato"));
        inner.add(Box.createVerticalStrut(12));
        inner.add(criarOpcaoEnvio(rbFreteNormal,  "R$ 15,00", "5 dias úteis"));
        inner.add(Box.createVerticalStrut(12));
        inner.add(criarOpcaoEnvio(rbFreteExpresso,"R$ 30,00", "2 dias úteis"));

        outer.add(inner);
        return outer;
    }

    private JRadioButton criarRadio(String text, String desc, ButtonGroup grupo) {
        JRadioButton rb = new JRadioButton(text);
        rb.setFont(UITheme.FONT_BODY_BOLD);
        rb.setForeground(UITheme.TEXT_PRIMARY);
        rb.setOpaque(false);
        grupo.add(rb);
        return rb;
    }

    private JPanel criarOpcaoEnvio(JRadioButton rb, String preco, String prazo) {
        JPanel p = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = rb.isSelected() ? new Color(40, 40, 20) : UITheme.BG_SECONDARY;
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                Color border = rb.isSelected() ? UITheme.ACCENT : UITheme.BORDER_ACCENT;
                g2.setColor(border);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        p.setLayout(new BorderLayout(16, 0));
        p.setMaximumSize(new Dimension(Short.MAX_VALUE, 64));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 20));
        p.setCursor(new Cursor(Cursor.HAND_CURSOR));

        p.add(rb, BorderLayout.WEST);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        right.setOpaque(false);

        JLabel prazoLabel = new JLabel(prazo);
        prazoLabel.setFont(UITheme.FONT_SMALL);
        prazoLabel.setForeground(UITheme.TEXT_MUTED);

        JLabel precoLabel = new JLabel(preco);
        precoLabel.setFont(UITheme.FONT_BODY_BOLD);
        precoLabel.setForeground(UITheme.ACCENT);

        right.add(prazoLabel);
        right.add(precoLabel);
        p.add(right, BorderLayout.EAST);

        p.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                rb.setSelected(true);
                p.repaint();
            }
        });
        rb.addChangeListener(e -> p.repaint());

        return p;
    }
}
