package org.grsstreet.view.screens;

import org.grsstreet.view.ui.UITheme;

import javax.swing.*;
import java.awt.*;

/**
 * Tela de suporte ao cliente do GR's Street.
 */
public class TelaSuporte extends JFrame {

    public TelaSuporte() {
        UITheme.configureFrame(this, "GR's Street — Suporte");

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_PRIMARY);
        setContentPane(root);

        root.add(UITheme.createHeader("Suporte ao Cliente"), BorderLayout.NORTH);

        // ─── Conteúdo ────────────────────────────────────────────────
        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(UITheme.BG_PRIMARY);

        JPanel card = UITheme.createCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(640, 430));

        JLabel titulo = UITheme.createSectionTitle("Como podemos ajudar?");
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titulo);
        card.add(Box.createVerticalStrut(6));

        JLabel sub = UITheme.createBodyLabel("Nossa equipe está pronta para te atender.");
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(sub);
        card.add(Box.createVerticalStrut(28));
        card.add(UITheme.createSeparator());
        card.add(Box.createVerticalStrut(24));

        addInfoItem(card, "💬", "E-mail", "suporte@grsstreet.com.br");
        card.add(Box.createVerticalStrut(16));
        addInfoItem(card, "📱", "WhatsApp", "(45) 99999-9999");
        card.add(Box.createVerticalStrut(16));
        addInfoItem(card, "📞", "Telefone", "(45) 4002-8922");
        card.add(Box.createVerticalStrut(16));
        addInfoItem(card, "⏰", "Horário de Atendimento", "Segunda a Sexta · 08h às 18h");
        card.add(Box.createVerticalStrut(28));
        card.add(UITheme.createSeparator());
        card.add(Box.createVerticalStrut(20));

        JLabel topicos = UITheme.createFieldLabel("PODEMOS AJUDAR COM:");
        topicos.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(topicos);
        card.add(Box.createVerticalStrut(10));

        String[] itens = {
                "Pedidos, trocas ou devoluções",
                "Problemas com login ou cadastro",
                "Informações sobre produtos e entregas"
        };
        for (String item : itens) {
            JLabel lbl = new JLabel("· " + item);
            lbl.setFont(UITheme.FONT_BODY);
            lbl.setForeground(UITheme.TEXT_SECONDARY);
            lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
            card.add(lbl);
            card.add(Box.createVerticalStrut(6));
        }

        card.add(Box.createVerticalStrut(24));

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

    private void addInfoItem(JPanel panel, String icon, String label, String value) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Short.MAX_VALUE, 36));

        JLabel iconLabel = new JLabel(icon + "  ");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));

        JLabel lbl = new JLabel(label + ": ");
        lbl.setFont(UITheme.FONT_BODY_BOLD);
        lbl.setForeground(UITheme.TEXT_PRIMARY);

        JLabel val = new JLabel(value);
        val.setFont(UITheme.FONT_BODY);
        val.setForeground(UITheme.ACCENT);

        row.add(iconLabel);
        row.add(lbl);
        row.add(val);
        panel.add(row);
    }
}
