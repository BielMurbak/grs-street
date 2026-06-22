package org.grsstreet.view.screens;

import org.grsstreet.model.user.ClienteEntity;
import org.grsstreet.session.Sessao;
import org.grsstreet.view.ui.UITheme;

import javax.swing.*;
import java.awt.*;

/**
 * Tela principal do cliente após login — hub de navegação do GR's Street.
 */
public class TelaMenuPrincipal extends JFrame {

    public TelaMenuPrincipal() {
        UITheme.configureFrame(this, "GR's Street — Início");

        ClienteEntity cliente = Sessao.getClienteLogado();
        String primeiroNome = cliente != null
                ? cliente.getPessoa().getNome().split(" ")[0]
                : "Cliente";

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_PRIMARY);
        setContentPane(root);

        // ─── Header ─────────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UITheme.BG_HEADER);
        header.setPreferredSize(new Dimension(0, UITheme.HEADER_HEIGHT));
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, UITheme.ACCENT),
                BorderFactory.createEmptyBorder(0, 30, 0, 30)
        ));

        JLabel brand = new JLabel("GR's Street");
        brand.setFont(new Font("Segoe UI", Font.BOLD, 22));
        brand.setForeground(UITheme.ACCENT);

        JLabel userLabel = new JLabel("Olá, " + primeiroNome);
        userLabel.setFont(UITheme.FONT_BODY);
        userLabel.setForeground(UITheme.TEXT_SECONDARY);

        header.add(brand, BorderLayout.WEST);
        header.add(userLabel, BorderLayout.EAST);
        root.add(header, BorderLayout.NORTH);

        // ─── Corpo ───────────────────────────────────────────────────
        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(UITheme.BG_PRIMARY);
        body.setBorder(BorderFactory.createEmptyBorder(50, 80, 40, 80));

        // Saudação
        JPanel saudacaoPanel = new JPanel();
        saudacaoPanel.setOpaque(false);
        saudacaoPanel.setLayout(new BoxLayout(saudacaoPanel, BoxLayout.Y_AXIS));

        JLabel saudacao1 = new JLabel("Bem-vindo de volta,");
        saudacao1.setFont(UITheme.FONT_SUBTITLE);
        saudacao1.setForeground(UITheme.TEXT_SECONDARY);
        saudacao1.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel saudacao2 = new JLabel(primeiroNome + ".");
        saudacao2.setFont(UITheme.FONT_TITLE);
        saudacao2.setForeground(UITheme.TEXT_PRIMARY);
        saudacao2.setAlignmentX(Component.LEFT_ALIGNMENT);

        saudacaoPanel.add(saudacao1);
        saudacaoPanel.add(saudacao2);
        body.add(saudacaoPanel, BorderLayout.NORTH);

        // Grid de cards de navegação
        JPanel grid = new JPanel(new GridLayout(2, 2, 20, 20));
        grid.setOpaque(false);
        grid.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));

        grid.add(createNavCard("🛍️", "Produtos", "Explore nossa coleção de tênis", () -> {
            dispose();
            new TelaProdutos().setVisible(true);
        }));

        grid.add(createNavCard("🛒", "Meu Carrinho", "Veja e gerencie seus itens", () -> {
            ClienteEntity c = Sessao.getClienteLogado();
            if (c == null) {
                JOptionPane.showMessageDialog(this, "Faça login para acessar o carrinho.");
                return;
            }
            dispose();
            new TelaCarrinho(c).setVisible(true);
        }));

        grid.add(createNavCard("💬", "Suporte ao Cliente", "Fale com nossa equipe", () -> {
            dispose();
            new TelaSuporte().setVisible(true);
        }));

        grid.add(createNavCard("🔒", "Segurança e Privacidade", "Suas informações protegidas", () -> {
            dispose();
            new TelaSeguranca().setVisible(true);
        }));

        body.add(grid, BorderLayout.CENTER);
        root.add(body, BorderLayout.CENTER);
        root.add(UITheme.createFooter(), BorderLayout.SOUTH);
    }

    private JPanel createNavCard(String icon, String title, String desc, Runnable action) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.setColor(UITheme.BORDER_ACCENT);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.dispose();
            }
        };
        card.setBackground(UITheme.BG_SECONDARY);
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        iconLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(UITheme.FONT_BODY_BOLD);
        titleLabel.setForeground(UITheme.TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descLabel = new JLabel(desc);
        descLabel.setFont(UITheme.FONT_SMALL);
        descLabel.setForeground(UITheme.TEXT_MUTED);
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(iconLabel);
        card.add(Box.createVerticalStrut(14));
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(descLabel);

        // Hover effect
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBackground(new Color(28, 28, 38));
                card.repaint();
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBackground(UITheme.BG_SECONDARY);
                card.repaint();
            }
            public void mouseClicked(java.awt.event.MouseEvent e) {
                action.run();
            }
        });

        return card;
    }
}
