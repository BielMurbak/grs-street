package org.grsstreet.view.ui;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Classe utilitária central de tema visual do sistema GR's Street.
 * Define paleta de cores, fontes, dimensões e componentes estilizados.
 */
public class UITheme {

    // ─── Paleta de Cores ──────────────────────────────────────────────
    public static final Color BG_PRIMARY      = new Color(15, 15, 18);     // Fundo geral escuro
    public static final Color BG_SECONDARY    = new Color(22, 22, 28);     // Cards e painéis
    public static final Color BG_HEADER       = new Color(10, 10, 13);     // Header/footer
    public static final Color ACCENT          = new Color(255, 214, 0);    // Amarelo ouro (identidade)
    public static final Color ACCENT_HOVER    = new Color(255, 230, 60);   // Hover do acento
    public static final Color ACCENT_DARK     = new Color(200, 165, 0);    // Pressed
    public static final Color TEXT_PRIMARY    = new Color(240, 240, 240);  // Texto principal
    public static final Color TEXT_SECONDARY  = new Color(160, 160, 170);  // Texto secundário
    public static final Color TEXT_MUTED      = new Color(90, 90, 100);    // Texto apagado
    public static final Color BORDER_SUBTLE   = new Color(35, 35, 45);     // Bordas sutis
    public static final Color BORDER_ACCENT   = new Color(60, 60, 75);     // Bordas cards
    public static final Color SUCCESS         = new Color(72, 199, 142);   // Verde sucesso
    public static final Color DANGER          = new Color(255, 100, 100);  // Vermelho erro
    public static final Color INPUT_BG        = new Color(28, 28, 36);     // Fundo dos inputs
    public static final Color INPUT_BORDER    = new Color(50, 50, 65);     // Borda dos inputs
    public static final Color INPUT_FOCUS     = new Color(255, 214, 0);    // Borda ao focar

    // ─── Fontes ───────────────────────────────────────────────────────
    public static final Font FONT_TITLE       = new Font("Segoe UI", Font.BOLD, 46);
    public static final Font FONT_SUBTITLE    = new Font("Segoe UI", Font.PLAIN, 26);
    public static final Font FONT_HEADING     = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FONT_BODY        = new Font("Segoe UI", Font.PLAIN, 16);
    public static final Font FONT_BODY_BOLD   = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_SMALL       = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_LABEL       = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_PRICE       = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_BTN         = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font FONT_BTN_SM      = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_HEADER      = new Font("Segoe UI", Font.BOLD, 28);

    // ─── Dimensões ────────────────────────────────────────────────────
    public static final Dimension WINDOW_SIZE = new Dimension(1080, 720);
    public static final int BTN_HEIGHT        = 48;
    public static final int BTN_HEIGHT_SM     = 38;
    public static final int INPUT_HEIGHT      = 42;
    public static final int HEADER_HEIGHT     = 64;
    public static final int CORNER_RADIUS     = 10;

    // ─── Aplicar tema global ──────────────────────────────────────────
    public static void applyGlobalTheme() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}

        UIManager.put("OptionPane.background", BG_SECONDARY);
        UIManager.put("Panel.background", BG_SECONDARY);
        UIManager.put("OptionPane.messageForeground", TEXT_PRIMARY);
        UIManager.put("Button.background", ACCENT);
        UIManager.put("Button.foreground", BG_PRIMARY);
        UIManager.put("Button.font", FONT_BTN);
        UIManager.put("OptionPane.buttonFont", FONT_BTN_SM);
        UIManager.put("TextField.background", INPUT_BG);
        UIManager.put("TextField.foreground", TEXT_PRIMARY);
        UIManager.put("TextField.caretForeground", ACCENT);
        UIManager.put("PasswordField.background", INPUT_BG);
        UIManager.put("PasswordField.foreground", TEXT_PRIMARY);
        UIManager.put("PasswordField.caretForeground", ACCENT);
        UIManager.put("ComboBox.background", INPUT_BG);
        UIManager.put("ComboBox.foreground", TEXT_PRIMARY);
        UIManager.put("ComboBox.selectionBackground", ACCENT);
        UIManager.put("ComboBox.selectionForeground", BG_PRIMARY);
        UIManager.put("RadioButton.background", BG_SECONDARY);
        UIManager.put("RadioButton.foreground", TEXT_PRIMARY);
        UIManager.put("CheckBox.background", BG_SECONDARY);
        UIManager.put("CheckBox.foreground", TEXT_PRIMARY);
        UIManager.put("ScrollBar.thumb", new Color(60, 60, 75));
        UIManager.put("ScrollBar.track", BG_PRIMARY);
        UIManager.put("Table.background", BG_SECONDARY);
        UIManager.put("Table.foreground", TEXT_PRIMARY);
        UIManager.put("Table.gridColor", BORDER_SUBTLE);
        UIManager.put("Table.selectionBackground", ACCENT);
        UIManager.put("Table.selectionForeground", BG_PRIMARY);
        UIManager.put("TableHeader.background", BG_HEADER);
        UIManager.put("TableHeader.foreground", ACCENT);
        UIManager.put("TableHeader.font", FONT_BODY_BOLD);
        UIManager.put("Label.foreground", TEXT_PRIMARY);
        UIManager.put("List.background", BG_SECONDARY);
        UIManager.put("List.foreground", TEXT_PRIMARY);
    }

    // ─── Janela base ─────────────────────────────────────────────────
    public static void configureFrame(JFrame frame, String title) {
        frame.setTitle(title);
        frame.setSize(WINDOW_SIZE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(BG_PRIMARY);
    }

    // ─── Header padrão ───────────────────────────────────────────────
    public static JPanel createHeader(String text) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_HEADER);
        header.setPreferredSize(new Dimension(0, HEADER_HEIGHT));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ACCENT));

        JLabel brand = new JLabel("GR's Street", JLabel.LEFT);
        brand.setFont(new Font("Segoe UI", Font.BOLD, 22));
        brand.setForeground(ACCENT);
        brand.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));

        JLabel pageTitle = new JLabel(text, JLabel.RIGHT);
        pageTitle.setFont(FONT_BODY);
        pageTitle.setForeground(TEXT_SECONDARY);
        pageTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 30));

        header.add(brand, BorderLayout.WEST);
        header.add(pageTitle, BorderLayout.EAST);
        return header;
    }

    // ─── Footer ──────────────────────────────────────────────────────
    public static JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(BG_HEADER);
        footer.setPreferredSize(new Dimension(0, 40));
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_SUBTLE));

        JLabel lbl = new JLabel("© 2025 GR's Street · Todos os direitos reservados", JLabel.CENTER);
        lbl.setFont(FONT_SMALL);
        lbl.setForeground(TEXT_MUTED);
        footer.add(lbl, BorderLayout.CENTER);
        return footer;
    }

    // ─── Botão primário ───────────────────────────────────────────────
    public static JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), CORNER_RADIUS, CORNER_RADIUS);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_BTN);
        btn.setBackground(ACCENT);
        btn.setForeground(BG_PRIMARY);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(btn.getPreferredSize().width, BTN_HEIGHT));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(ACCENT_HOVER); }
            public void mouseExited(MouseEvent e) { btn.setBackground(ACCENT); }
            public void mousePressed(MouseEvent e) { btn.setBackground(ACCENT_DARK); }
            public void mouseReleased(MouseEvent e) { btn.setBackground(ACCENT_HOVER); }
        });
        return btn;
    }

    // ─── Botão secundário (ghost) ─────────────────────────────────────
    public static JButton createSecondaryButton(String text) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), CORNER_RADIUS, CORNER_RADIUS);
                g2.setColor(BORDER_ACCENT);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, CORNER_RADIUS, CORNER_RADIUS);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_BTN);
        btn.setBackground(BG_SECONDARY);
        btn.setForeground(TEXT_PRIMARY);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(btn.getPreferredSize().width, BTN_HEIGHT));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(new Color(35, 35, 45)); }
            public void mouseExited(MouseEvent e) { btn.setBackground(BG_SECONDARY); }
        });
        return btn;
    }

    // ─── Botão perigo (vermelho) ──────────────────────────────────────
    public static JButton createDangerButton(String text) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), CORNER_RADIUS, CORNER_RADIUS);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_BTN_SM);
        btn.setBackground(new Color(180, 50, 50));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(DANGER); }
            public void mouseExited(MouseEvent e) { btn.setBackground(new Color(180, 50, 50)); }
        });
        return btn;
    }

    // ─── Input estilizado ─────────────────────────────────────────────
    public static JTextField createTextField() {
        JTextField field = new JTextField();
        styleInputField(field);
        return field;
    }

    public static JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        styleInputField(field);
        return field;
    }

    private static void styleInputField(JComponent field) {
        field.setBackground(INPUT_BG);
        field.setForeground(TEXT_PRIMARY);
        field.setFont(FONT_BODY);
        if (field instanceof javax.swing.text.JTextComponent) {
            ((javax.swing.text.JTextComponent) field).setCaretColor(ACCENT);
        }
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(INPUT_BORDER, 1),
                BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
        field.setMaximumSize(new Dimension(Short.MAX_VALUE, INPUT_HEIGHT));
        field.setPreferredSize(new Dimension(400, INPUT_HEIGHT));
    }

    // ─── Label para campo ─────────────────────────────────────────────
    public static JLabel createFieldLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(TEXT_SECONDARY);
        return lbl;
    }

    // ─── Painel de campo (label + input) ──────────────────────────────
    public static JPanel createFieldPanel(String labelText, JComponent input) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lbl = createFieldLabel(labelText.toUpperCase());
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(lbl);
        panel.add(Box.createVerticalStrut(6));
        input.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(input);
        panel.add(Box.createVerticalStrut(18));
        return panel;
    }

    // ─── Card painel ──────────────────────────────────────────────────
    public static JPanel createCard() {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_SECONDARY);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.setColor(BORDER_ACCENT);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(28, 32, 28, 32));
        return card;
    }

    // ─── ScrollPane estilizado ────────────────────────────────────────
    public static JScrollPane createScrollPane(Component view) {
        JScrollPane sp = new JScrollPane(view);
        sp.setBorder(BorderFactory.createEmptyBorder());
        sp.setBackground(BG_PRIMARY);
        sp.getViewport().setBackground(BG_PRIMARY);
        sp.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        sp.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        sp.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                thumbColor = new Color(60, 60, 75);
                trackColor = BG_PRIMARY;
            }
            @Override protected JButton createDecreaseButton(int o) { return zeroButton(); }
            @Override protected JButton createIncreaseButton(int o) { return zeroButton(); }
            private JButton zeroButton() {
                JButton b = new JButton();
                b.setPreferredSize(new Dimension(0, 0));
                return b;
            }
        });
        return sp;
    }

    // ─── Separador ────────────────────────────────────────────────────
    public static JSeparator createSeparator() {
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER_SUBTLE);
        sep.setBackground(BORDER_SUBTLE);
        sep.setMaximumSize(new Dimension(Short.MAX_VALUE, 1));
        return sep;
    }

    // ─── Título de seção ─────────────────────────────────────────────
    public static JLabel createSectionTitle(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_HEADING);
        lbl.setForeground(TEXT_PRIMARY);
        return lbl;
    }

    // ─── Texto normal ────────────────────────────────────────────────
    public static JLabel createBodyLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_BODY);
        lbl.setForeground(TEXT_SECONDARY);
        return lbl;
    }

    // ─── Painel com fundo principal ───────────────────────────────────
    public static JPanel createMainPanel() {
        JPanel p = new JPanel();
        p.setBackground(BG_PRIMARY);
        return p;
    }
}
