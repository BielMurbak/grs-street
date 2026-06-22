package org.grsstreet.view.screens;

import org.grsstreet.model.carrinho.CarrinhoEntity;
import org.grsstreet.model.carrinho.ItemCarrinhoEntity;
import org.grsstreet.model.user.ClienteEntity;
import org.grsstreet.service.CarrinhoService;
import org.grsstreet.view.ui.UITheme;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Tela do carrinho de compras do cliente no GR's Street.
 */
public class TelaCarrinho extends JFrame {

    private final ClienteEntity cliente;
    private final CarrinhoService carrinhoService = new CarrinhoService();

    private JPanel painelItens;
    private JLabel labelTotal;
    private JLabel labelDesconto;
    private JButton btnFinalizar;

    public TelaCarrinho(ClienteEntity cliente) {
        this.cliente = cliente;
        UITheme.configureFrame(this, "GR's Street — Carrinho");

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_PRIMARY);
        setContentPane(root);

        // ─── Header ─────────────────────────────────────────────────
        root.add(UITheme.createHeader("Carrinho de Compras"), BorderLayout.NORTH);

        // ─── Painel de itens ─────────────────────────────────────────
        painelItens = new JPanel();
        painelItens.setBackground(UITheme.BG_PRIMARY);
        painelItens.setLayout(new BoxLayout(painelItens, BoxLayout.Y_AXIS));
        painelItens.setBorder(BorderFactory.createEmptyBorder(20, 28, 20, 28));

        JScrollPane scroll = UITheme.createScrollPane(painelItens);
        root.add(scroll, BorderLayout.CENTER);

        // ─── Painel de resumo inferior ───────────────────────────────
        JPanel resumo = new JPanel(new BorderLayout());
        resumo.setBackground(UITheme.BG_HEADER);
        resumo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.BORDER_SUBTLE),
                BorderFactory.createEmptyBorder(16, 28, 16, 28)
        ));

        JPanel valoresPanel = new JPanel();
        valoresPanel.setOpaque(false);
        valoresPanel.setLayout(new BoxLayout(valoresPanel, BoxLayout.Y_AXIS));

        labelDesconto = new JLabel("Desconto: R$ 0,00");
        labelDesconto.setFont(UITheme.FONT_BODY);
        labelDesconto.setForeground(UITheme.SUCCESS);

        labelTotal = new JLabel("Total: R$ 0,00");
        labelTotal.setFont(UITheme.FONT_PRICE);
        labelTotal.setForeground(UITheme.TEXT_PRIMARY);

        valoresPanel.add(labelDesconto);
        valoresPanel.add(Box.createVerticalStrut(4));
        valoresPanel.add(labelTotal);

        JPanel botoesPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 0));
        botoesPanel.setOpaque(false);

        JButton btnVoltar = UITheme.createSecondaryButton("← Produtos");
        btnVoltar.setPreferredSize(new Dimension(160, UITheme.BTN_HEIGHT_SM));

        btnFinalizar = UITheme.createPrimaryButton("Finalizar Compra →");
        btnFinalizar.setPreferredSize(new Dimension(200, UITheme.BTN_HEIGHT_SM));
        btnFinalizar.setEnabled(false);

        botoesPanel.add(btnVoltar);
        botoesPanel.add(btnFinalizar);

        resumo.add(valoresPanel, BorderLayout.WEST);
        resumo.add(botoesPanel, BorderLayout.EAST);
        root.add(resumo, BorderLayout.SOUTH);

        // ─── Ações ───────────────────────────────────────────────────
        btnVoltar.addActionListener(e -> {
            dispose();
            new TelaProdutos().setVisible(true);
        });

        btnFinalizar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Confirmar a finalização da compra?",
                    "Finalizar Compra", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                CarrinhoEntity carrinho = carrinhoService.buscarCarrinhoAtivoComItens(cliente);
                double valorCarrinho = carrinhoService.calcularTotalCarrinho(carrinho);
                double desconto = carrinhoService.calcularDesconto(carrinho);
                double valorComDesconto = valorCarrinho - desconto;
                dispose();
                new TelaEnvio(cliente, valorComDesconto).setVisible(true);
            }
        });

        carregarCarrinho();
        setVisible(true);
    }

    private void carregarCarrinho() {
        painelItens.removeAll();

        List<ItemCarrinhoEntity> itens = carrinhoService.listarItensCarrinho(cliente);

        if (itens == null || itens.isEmpty()) {
            JPanel emptyState = new JPanel();
            emptyState.setOpaque(false);
            emptyState.setLayout(new BoxLayout(emptyState, BoxLayout.Y_AXIS));
            emptyState.setBorder(BorderFactory.createEmptyBorder(80, 0, 0, 0));

            JLabel icon = new JLabel("🛒", SwingConstants.CENTER);
            icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 52));
            icon.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel msg = new JLabel("Seu carrinho está vazio");
            msg.setFont(UITheme.FONT_HEADING);
            msg.setForeground(UITheme.TEXT_SECONDARY);
            msg.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel sub = new JLabel("Adicione produtos para continuar");
            sub.setFont(UITheme.FONT_BODY);
            sub.setForeground(UITheme.TEXT_MUTED);
            sub.setAlignmentX(Component.CENTER_ALIGNMENT);

            emptyState.add(icon);
            emptyState.add(Box.createVerticalStrut(18));
            emptyState.add(msg);
            emptyState.add(Box.createVerticalStrut(8));
            emptyState.add(sub);

            painelItens.add(emptyState);

            labelTotal.setText("Total: R$ 0,00");
            labelDesconto.setText("Desconto: R$ 0,00");
            btnFinalizar.setEnabled(false);
            revalidate();
            repaint();
            return;
        }

        btnFinalizar.setEnabled(true);
        double total = 0;

        for (ItemCarrinhoEntity item : itens) {
            JPanel row = criarLinhaItem(item);
            painelItens.add(row);
            painelItens.add(Box.createVerticalStrut(12));
            total += item.getQuantidade() * item.getProduto().getPreco();
        }

        CarrinhoEntity carrinho = carrinhoService.buscarCarrinhoAtivoComItens(cliente);
        double desconto = carrinhoService.calcularDesconto(carrinho);
        double totalComDesconto = total - desconto;

        labelTotal.setText(String.format("Total: R$ %.2f", totalComDesconto).replace('.', ','));
        labelDesconto.setText(String.format("Desconto: R$ %.2f", desconto).replace('.', ','));

        revalidate();
        repaint();
    }

    private JPanel criarLinhaItem(ItemCarrinhoEntity item) {
        JPanel row = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(UITheme.BG_SECONDARY);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(UITheme.BORDER_ACCENT);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.dispose();
            }
        };
        row.setOpaque(false);
        row.setLayout(new BorderLayout(16, 0));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        row.setPreferredSize(new Dimension(0, 120));
        row.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        // Imagem
        String caminho = item.getProduto().getImagem();
        JLabel imgLabel;
        if (caminho != null && !caminho.isEmpty()) {
            try {
                ImageIcon icon = new ImageIcon(caminho);
                Image img = icon.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
                imgLabel = new JLabel(new ImageIcon(img));
            } catch (Exception e) {
                imgLabel = new JLabel("Img");
            }
        } else {
            imgLabel = new JLabel("Sem img");
        }
        imgLabel.setPreferredSize(new Dimension(90, 90));
        imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        row.add(imgLabel, BorderLayout.WEST);

        // Info
        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));

        JLabel nome = new JLabel(item.getProduto().getNome());
        nome.setFont(UITheme.FONT_BODY_BOLD);
        nome.setForeground(UITheme.TEXT_PRIMARY);

        double subtotal = item.getQuantidade() * item.getProduto().getPreco();

        JLabel detalhe = new JLabel(String.format(
                "Qtd: %d  ·  Unitário: R$ %.2f", item.getQuantidade(), item.getProduto().getPreco()
        ).replace('.', ','));
        detalhe.setFont(UITheme.FONT_SMALL);
        detalhe.setForeground(UITheme.TEXT_SECONDARY);

        JLabel sub = new JLabel(String.format("Subtotal: R$ %.2f", subtotal).replace('.', ','));
        sub.setFont(UITheme.FONT_BODY_BOLD);
        sub.setForeground(UITheme.ACCENT);

        info.add(nome);
        info.add(Box.createVerticalStrut(6));
        info.add(detalhe);
        info.add(Box.createVerticalStrut(4));
        info.add(sub);
        row.add(info, BorderLayout.CENTER);

        // Botão remover
        JButton btnRemover = UITheme.createDangerButton("Remover");
        btnRemover.setPreferredSize(new Dimension(100, UITheme.BTN_HEIGHT_SM));
        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        btnWrapper.setOpaque(false);
        btnWrapper.setPreferredSize(new Dimension(110, 90));
        btnWrapper.add(btnRemover);
        row.add(btnWrapper, BorderLayout.EAST);

        btnRemover.addActionListener(e -> {
            int resp = JOptionPane.showConfirmDialog(this,
                    "Remover \"" + item.getProduto().getNome() + "\" do carrinho?",
                    "Remover Item", JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                carrinhoService.removerDoCarrinho(cliente, item.getProduto());
                carregarCarrinho();
            }
        });

        return row;
    }
}
