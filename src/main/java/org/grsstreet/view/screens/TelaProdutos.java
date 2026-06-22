package org.grsstreet.view.screens;

import org.grsstreet.model.product.ProdutoEntity;
import org.grsstreet.model.user.ClienteEntity;
import org.grsstreet.service.ProdutoService;
import org.grsstreet.session.Sessao;
import org.grsstreet.view.ui.UITheme;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Tela de listagem de produtos disponíveis para compra no GR's Street.
 */
public class TelaProdutos extends JFrame {

    private ProdutoService produtoService = new ProdutoService();

    public TelaProdutos() {
        UITheme.configureFrame(this, "GR's Street — Produtos");

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_PRIMARY);
        setContentPane(root);

        // ─── Header ─────────────────────────────────────────────────
        root.add(UITheme.createHeader("Produtos"), BorderLayout.NORTH);

        // ─── Grid de produtos ────────────────────────────────────────
        List<ProdutoEntity> produtos = produtoService.listarProdutos();

        JPanel gridWrapper = new JPanel();
        gridWrapper.setBackground(UITheme.BG_PRIMARY);
        gridWrapper.setLayout(new BoxLayout(gridWrapper, BoxLayout.Y_AXIS));
        gridWrapper.setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));

        JLabel heading = UITheme.createSectionTitle("Nossa Coleção");
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);
        gridWrapper.add(heading);

        JLabel subheading = new JLabel(produtos.size() + " produtos disponíveis");
        subheading.setFont(UITheme.FONT_SMALL);
        subheading.setForeground(UITheme.TEXT_MUTED);
        subheading.setAlignmentX(Component.LEFT_ALIGNMENT);
        gridWrapper.add(subheading);
        gridWrapper.add(Box.createVerticalStrut(24));

        JPanel grid = new JPanel(new GridLayout(0, 3, 18, 18));
        grid.setBackground(UITheme.BG_PRIMARY);
        grid.setAlignmentX(Component.LEFT_ALIGNMENT);

        for (ProdutoEntity produto : produtos) {
            grid.add(criarCardProduto(produto));
        }

        gridWrapper.add(grid);

        JScrollPane scroll = UITheme.createScrollPane(gridWrapper);
        root.add(scroll, BorderLayout.CENTER);

        // ─── Barra inferior ──────────────────────────────────────────
        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 14));
        bottomBar.setBackground(UITheme.BG_HEADER);
        bottomBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.BORDER_SUBTLE));

        JButton btnVoltar = UITheme.createSecondaryButton("← Voltar ao Menu");
        btnVoltar.setPreferredSize(new Dimension(190, UITheme.BTN_HEIGHT_SM));

        JButton btnCarrinho = UITheme.createPrimaryButton("Ver Carrinho →");
        btnCarrinho.setPreferredSize(new Dimension(180, UITheme.BTN_HEIGHT_SM));

        bottomBar.add(btnVoltar);
        bottomBar.add(btnCarrinho);
        root.add(bottomBar, BorderLayout.SOUTH);

        // ─── Ações ───────────────────────────────────────────────────
        btnVoltar.addActionListener(e -> {
            dispose();
            new TelaMenuPrincipal().setVisible(true);
        });

        btnCarrinho.addActionListener(e -> {
            ClienteEntity clienteLogado = Sessao.getClienteLogado();
            if (clienteLogado == null) {
                JOptionPane.showMessageDialog(this, "Você precisa estar logado.");
                return;
            }
            dispose();
            new TelaCarrinho(clienteLogado).setVisible(true);
        });
    }

    private JPanel criarCardProduto(ProdutoEntity produto) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(UITheme.BG_SECONDARY);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(UITheme.BORDER_ACCENT);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        // Imagem
        JLabel imagemLabel;
        try {
            ImageIcon icon = new ImageIcon(produto.getImagem());
            Image img = icon.getImage().getScaledInstance(280, 220, Image.SCALE_SMOOTH);
            imagemLabel = new JLabel(new ImageIcon(img));
            imagemLabel.setHorizontalAlignment(SwingConstants.CENTER);
            imagemLabel.setBackground(new Color(18, 18, 24));
            imagemLabel.setOpaque(true);
            imagemLabel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        } catch (Exception e) {
            imagemLabel = new JLabel("Sem imagem", SwingConstants.CENTER);
            imagemLabel.setFont(UITheme.FONT_SMALL);
            imagemLabel.setForeground(UITheme.TEXT_MUTED);
            imagemLabel.setPreferredSize(new Dimension(280, 220));
            imagemLabel.setBackground(new Color(18, 18, 24));
            imagemLabel.setOpaque(true);
        }
        card.add(imagemLabel, BorderLayout.NORTH);

        // Info
        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setBorder(BorderFactory.createEmptyBorder(14, 16, 16, 16));

        JLabel nome = new JLabel(produto.getNome());
        nome.setFont(UITheme.FONT_BODY_BOLD);
        nome.setForeground(UITheme.TEXT_PRIMARY);
        nome.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel preco = new JLabel(String.format("R$ %.2f", produto.getPreco()).replace('.', ','));
        preco.setFont(UITheme.FONT_PRICE);
        preco.setForeground(UITheme.ACCENT);
        preco.setAlignmentX(Component.LEFT_ALIGNMENT);

        String estoqueTexto = produto.getQuantidade() > 0
                ? produto.getQuantidade() + " em estoque"
                : "Sem estoque";
        Color estoqueCor = produto.getQuantidade() > 0 ? UITheme.SUCCESS : UITheme.DANGER;
        JLabel estoque = new JLabel(estoqueTexto);
        estoque.setFont(UITheme.FONT_SMALL);
        estoque.setForeground(estoqueCor);
        estoque.setAlignmentX(Component.LEFT_ALIGNMENT);

        info.add(nome);
        info.add(Box.createVerticalStrut(6));
        info.add(preco);
        info.add(Box.createVerticalStrut(4));
        info.add(estoque);
        info.add(Box.createVerticalStrut(12));

        JButton btnAdd = UITheme.createPrimaryButton("Adicionar ao Carrinho");
        btnAdd.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnAdd.setMaximumSize(new Dimension(Short.MAX_VALUE, UITheme.BTN_HEIGHT_SM));
        btnAdd.setFont(UITheme.FONT_BTN_SM);
        btnAdd.setEnabled(produto.getQuantidade() > 0);

        info.add(btnAdd);
        card.add(info, BorderLayout.CENTER);

        // Ação
        btnAdd.addActionListener(e -> {
            ClienteEntity clienteLogado = Sessao.getClienteLogado();
            if (clienteLogado == null) {
                JOptionPane.showMessageDialog(this, "Você precisa estar logado.");
                return;
            }

            String qtdStr = JOptionPane.showInputDialog(this,
                    "Quantidade para: " + produto.getNome(), "1");
            if (qtdStr == null) return;

            int qtd;
            try {
                qtd = Integer.parseInt(qtdStr.trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Quantidade inválida.");
                return;
            }

            if (qtd <= 0) {
                JOptionPane.showMessageDialog(this, "Quantidade deve ser maior que zero.");
                return;
            }

            try {
                produtoService.adicionarAoCarrinho(clienteLogado, produto, qtd);
                JOptionPane.showMessageDialog(this, "Produto adicionado ao carrinho!");
                dispose();
                new TelaProdutos().setVisible(true);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        return card;
    }
}
