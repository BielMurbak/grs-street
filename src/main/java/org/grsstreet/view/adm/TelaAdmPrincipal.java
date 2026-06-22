package org.grsstreet.view.adm;

import org.grsstreet.view.adm.administrador.CadastrarAdm;
import org.grsstreet.view.adm.administrador.ListarAdms;
import org.grsstreet.view.adm.administrador.RemoverAdm;
import org.grsstreet.view.adm.cliente.CadastrarCliente;
import org.grsstreet.view.adm.cliente.ListarClientes;
import org.grsstreet.view.adm.cliente.RemoverCliente;
import org.grsstreet.view.adm.produto.CadastrarProduto;
import org.grsstreet.view.adm.produto.ListarProdutos;
import org.grsstreet.view.adm.produto.RemoverProduto;
import org.grsstreet.view.screens.TelaLogin;
import org.grsstreet.view.ui.UITheme;

import javax.swing.*;
import javax.swing.SwingUtilities;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import static java.lang.System.exit;

/**
 * Painel administrativo do sistema GR's Street.
 * Organiza as funções de gerenciamento em grupos com design refinado.
 */
public class TelaAdmPrincipal extends JFrame {

    public TelaAdmPrincipal() {
        UITheme.applyGlobalTheme();
        setTitle("GR's Street — Painel Administrativo");
        setSize(UITheme.WINDOW_SIZE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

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
        JLabel adminBadge = new JLabel("ADMINISTRADOR");
        adminBadge.setFont(UITheme.FONT_LABEL);
        adminBadge.setForeground(UITheme.TEXT_MUTED);
        header.add(brand, BorderLayout.WEST);
        header.add(adminBadge, BorderLayout.EAST);
        root.add(header, BorderLayout.NORTH);

        // ─── Conteúdo com scroll ─────────────────────────────────────
        JPanel content = new JPanel();
        content.setBackground(UITheme.BG_PRIMARY);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(32, 48, 32, 48));

        JLabel pageTitle = new JLabel("Painel de Controle");
        pageTitle.setFont(UITheme.FONT_TITLE);
        pageTitle.setForeground(UITheme.TEXT_PRIMARY);
        pageTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(pageTitle);

        JLabel pageSub = new JLabel("Gerencie clientes, produtos e administradores");
        pageSub.setFont(UITheme.FONT_BODY);
        pageSub.setForeground(UITheme.TEXT_MUTED);
        pageSub.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(pageSub);
        content.add(Box.createVerticalStrut(32));

        // ─── Grupo: Clientes ────────────────────────────────────────
        content.add(criarGrupoLabel("👥  Clientes"));
        content.add(Box.createVerticalStrut(12));

        JPanel gridClientes = new JPanel(new GridLayout(1, 3, 16, 0));
        gridClientes.setOpaque(false);
        gridClientes.setAlignmentX(Component.LEFT_ALIGNMENT);
        gridClientes.setMaximumSize(new Dimension(Short.MAX_VALUE, 90));

        gridClientes.add(criarCard("Cadastrar Cliente", "Adicionar novo cliente", () -> { new CadastrarCliente(); dispose(); }));
        gridClientes.add(criarCard("Listar Clientes",   "Ver todos os clientes",  () -> { new ListarClientes(); dispose(); }));
        gridClientes.add(criarCard("Remover Cliente",   "Excluir um cliente",     () -> { new RemoverCliente(); dispose(); }));
        content.add(gridClientes);
        content.add(Box.createVerticalStrut(28));

        // ─── Grupo: Produtos ────────────────────────────────────────
        content.add(criarGrupoLabel("👟  Produtos"));
        content.add(Box.createVerticalStrut(12));

        JPanel gridProdutos = new JPanel(new GridLayout(1, 3, 16, 0));
        gridProdutos.setOpaque(false);
        gridProdutos.setAlignmentX(Component.LEFT_ALIGNMENT);
        gridProdutos.setMaximumSize(new Dimension(Short.MAX_VALUE, 90));

        gridProdutos.add(criarCard("Cadastrar Produto", "Adicionar novo produto", () -> { new CadastrarProduto(); dispose(); }));
        gridProdutos.add(criarCard("Listar Produtos",   "Ver todos os produtos",  () -> { new ListarProdutos(); dispose(); }));
        gridProdutos.add(criarCard("Remover Produto",   "Excluir um produto",     () -> { new RemoverProduto(); dispose(); }));
        content.add(gridProdutos);
        content.add(Box.createVerticalStrut(28));

        // ─── Grupo: Administradores ──────────────────────────────────
        content.add(criarGrupoLabel("🔑  Administradores"));
        content.add(Box.createVerticalStrut(12));

        JPanel gridAdm = new JPanel(new GridLayout(1, 3, 16, 0));
        gridAdm.setOpaque(false);
        gridAdm.setAlignmentX(Component.LEFT_ALIGNMENT);
        gridAdm.setMaximumSize(new Dimension(Short.MAX_VALUE, 90));

        gridAdm.add(criarCard("Adicionar Admin", "Novo administrador",    () -> { new CadastrarAdm(); dispose(); }));
        gridAdm.add(criarCard("Listar Admins",   "Ver administradores",   () -> { new ListarAdms(); dispose(); }));
        gridAdm.add(criarCard("Remover Admin",   "Excluir administrador", () -> { new RemoverAdm(); dispose(); }));
        content.add(gridAdm);
        content.add(Box.createVerticalStrut(32));
        content.add(UITheme.createSeparator());
        content.add(Box.createVerticalStrut(24));

        // ─── Ações do sistema ────────────────────────────────────────
        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 0));
        acoes.setOpaque(false);
        acoes.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnUser = UITheme.createSecondaryButton("Acessar Sistema Cliente");
        btnUser.setPreferredSize(new Dimension(230, UITheme.BTN_HEIGHT));

        JButton btnSair = UITheme.createDangerButton("Encerrar Sistema");
        btnSair.setPreferredSize(new Dimension(180, UITheme.BTN_HEIGHT));

        acoes.add(btnUser);
        acoes.add(btnSair);
        content.add(acoes);

        btnUser.addActionListener(e -> {
            dispose();
            new TelaLogin().setVisible(true);
        });
        btnSair.addActionListener(e -> {
            int opt = JOptionPane.showConfirmDialog(this, "Deseja encerrar o sistema?", "Encerrar", JOptionPane.YES_NO_OPTION);
            if (opt == JOptionPane.YES_OPTION) exit(0);
        });

        JScrollPane scroll = UITheme.createScrollPane(content);
        root.add(scroll, BorderLayout.CENTER);
        root.add(UITheme.createFooter(), BorderLayout.SOUTH);

        setVisible(true);
    }

    private JLabel criarGrupoLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(UITheme.FONT_BODY_BOLD);
        lbl.setForeground(UITheme.TEXT_SECONDARY);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JPanel criarCard(String titulo, String desc, Runnable acao) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(UITheme.BORDER_ACCENT);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.dispose();
            }
        };
        card.setBackground(UITheme.BG_SECONDARY);
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel t = new JLabel(titulo);
        t.setFont(UITheme.FONT_BODY_BOLD);
        t.setForeground(UITheme.TEXT_PRIMARY);
        t.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel d = new JLabel(desc);
        d.setFont(UITheme.FONT_SMALL);
        d.setForeground(UITheme.TEXT_MUTED);
        d.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(t);
        card.add(Box.createVerticalStrut(4));
        card.add(d);

        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(28, 28, 38));
                card.repaint();
            }
            public void mouseExited(MouseEvent e) {
                card.setBackground(UITheme.BG_SECONDARY);
                card.repaint();
            }
            public void mouseClicked(MouseEvent e) { acao.run(); }
        });

        return card;
    }

    public static void main(String[] args) {
        UITheme.applyGlobalTheme();
        SwingUtilities.invokeLater(TelaAdmPrincipal::new);
    }
}
