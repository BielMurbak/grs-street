package org.grsstreet.view.screens;

import org.grsstreet.view.ui.UITheme;

import javax.swing.*;
import java.awt.*;

/**
 * Tela de segurança e privacidade do GR's Street.
 */
public class TelaSeguranca extends JFrame {

    public TelaSeguranca() {
        UITheme.configureFrame(this, "GR's Street — Segurança e Privacidade");

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_PRIMARY);
        setContentPane(root);

        root.add(UITheme.createHeader("Segurança e Privacidade"), BorderLayout.NORTH);

        // ─── Conteúdo ────────────────────────────────────────────────
        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(UITheme.BG_PRIMARY);

        JPanel card = UITheme.createCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(640, 460));

        JLabel titulo = UITheme.createSectionTitle("Sua segurança é prioridade");
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titulo);
        card.add(Box.createVerticalStrut(6));

        JLabel sub = UITheme.createBodyLabel("Veja como protegemos seus dados e transações.");
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(sub);
        card.add(Box.createVerticalStrut(28));
        card.add(UITheme.createSeparator());
        card.add(Box.createVerticalStrut(24));

        addSegItem(card, "🔐", "Criptografia de Dados",
                "Seus dados são protegidos com criptografia de ponta a ponta.");
        card.add(Box.createVerticalStrut(18));

        addSegItem(card, "🚫", "Privacidade Garantida",
                "Nunca compartilhamos suas informações com terceiros.");
        card.add(Box.createVerticalStrut(18));

        addSegItem(card, "💳", "Pagamentos Seguros",
                "Utilizamos plataformas certificadas e confiáveis para todas as transações.");
        card.add(Box.createVerticalStrut(18));

        addSegItem(card, "✅", "Certificado SSL",
                "Conexão segura e criptografada em todo o site.");
        card.add(Box.createVerticalStrut(18));

        addSegItem(card, "📋", "Conformidade com a LGPD",
                "Operamos em plena conformidade com a Lei Geral de Proteção de Dados.");
        card.add(Box.createVerticalStrut(28));

        card.add(UITheme.createSeparator());
        card.add(Box.createVerticalStrut(20));

        JButton btnVoltar = UITheme.createPrimaryButton("← Voltar ao Menu");
        btnVoltar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnVoltar.setMaximumSize(new Dimension(220, UITheme.BTN_HEIGHT));
        card.add(btnVoltar);

        btnVoltar.addActionListener(e -> {
            dispose();
            new TelaMenuPrincipal().setVisible(true);
        });

        center.add(card);
        root.add(center, BorderLayout.CENTER);
        root.add(UITheme.createFooter(), BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addSegItem(JPanel panel, String icon, String titulo, String desc) {
        JPanel row = new JPanel(new BorderLayout(14, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Short.MAX_VALUE, 56));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 26));
        iconLabel.setPreferredSize(new Dimension(36, 36));
        iconLabel.setVerticalAlignment(SwingConstants.TOP);

        JPanel texto = new JPanel();
        texto.setOpaque(false);
        texto.setLayout(new BoxLayout(texto, BoxLayout.Y_AXIS));

        JLabel t = new JLabel(titulo);
        t.setFont(UITheme.FONT_BODY_BOLD);
        t.setForeground(UITheme.TEXT_PRIMARY);

        JLabel d = new JLabel(desc);
        d.setFont(UITheme.FONT_SMALL);
        d.setForeground(UITheme.TEXT_MUTED);

        texto.add(t);
        texto.add(d);

        row.add(iconLabel, BorderLayout.WEST);
        row.add(texto, BorderLayout.CENTER);
        panel.add(row);
    }
}
