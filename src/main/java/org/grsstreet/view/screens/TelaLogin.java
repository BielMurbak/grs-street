package org.grsstreet.view.screens;

import org.grsstreet.model.user.ClienteEntity;
import org.grsstreet.repository.AdministradorRepository;
import org.grsstreet.repository.ClienteRepository;
import org.grsstreet.session.Sessao;
import org.grsstreet.view.adm.TelaAdmPrincipal;
import org.grsstreet.view.ui.UITheme;

import javax.swing.*;
import java.awt.*;

/**
 * Tela de login do sistema GR's Street.
 */
public class TelaLogin extends JFrame {

    public TelaLogin() {
        UITheme.applyGlobalTheme();
        UITheme.configureFrame(this, "GR's Street — Login");

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_PRIMARY);
        setContentPane(root);

        // ─── Coluna esquerda: branding ──────────────────────────────
        JPanel branding = new JPanel();
        branding.setBackground(UITheme.BG_HEADER);
        branding.setPreferredSize(new Dimension(400, 0));
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, UITheme.BORDER_SUBTLE),
                BorderFactory.createEmptyBorder(0, 50, 0, 50)
        ));

        branding.add(Box.createVerticalGlue());

        JLabel logoLabel = new JLabel("GR's");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 72));
        logoLabel.setForeground(UITheme.ACCENT);
        logoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        branding.add(logoLabel);

        JLabel logoLabel2 = new JLabel("Street");
        logoLabel2.setFont(new Font("Segoe UI", Font.BOLD, 72));
        logoLabel2.setForeground(UITheme.TEXT_PRIMARY);
        logoLabel2.setAlignmentX(Component.LEFT_ALIGNMENT);
        branding.add(logoLabel2);

        branding.add(Box.createVerticalStrut(24));

        JLabel tagline = new JLabel("<html>Tênis de qualidade,<br>estilo sem compromisso.</html>");
        tagline.setFont(UITheme.FONT_BODY);
        tagline.setForeground(UITheme.TEXT_MUTED);
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);
        branding.add(tagline);

        branding.add(Box.createVerticalGlue());

        // ─── Coluna direita: formulário ──────────────────────────────
        JPanel formWrapper = new JPanel(new GridBagLayout());
        formWrapper.setBackground(UITheme.BG_PRIMARY);

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setOpaque(false);
        form.setPreferredSize(new Dimension(340, 420));

        JLabel titulo = new JLabel("Entrar na sua conta");
        titulo.setFont(UITheme.FONT_HEADING);
        titulo.setForeground(UITheme.TEXT_PRIMARY);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.add(titulo);

        JLabel subtitulo = new JLabel("Bem-vindo de volta");
        subtitulo.setFont(UITheme.FONT_BODY);
        subtitulo.setForeground(UITheme.TEXT_MUTED);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.add(subtitulo);

        form.add(Box.createVerticalStrut(36));

        JTextField campoUsuario = UITheme.createTextField();
        form.add(UITheme.createFieldPanel("Usuário", campoUsuario));

        JPasswordField campoSenha = UITheme.createPasswordField();
        form.add(UITheme.createFieldPanel("Senha", campoSenha));

        form.add(Box.createVerticalStrut(10));

        JButton btnEntrar = UITheme.createPrimaryButton("Entrar");
        btnEntrar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnEntrar.setMaximumSize(new Dimension(Short.MAX_VALUE, UITheme.BTN_HEIGHT));
        form.add(btnEntrar);

        form.add(Box.createVerticalStrut(14));

        JButton btnCadastrar = UITheme.createSecondaryButton("Criar nova conta");
        btnCadastrar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnCadastrar.setMaximumSize(new Dimension(Short.MAX_VALUE, UITheme.BTN_HEIGHT));
        form.add(btnCadastrar);

        formWrapper.add(form);
        root.add(branding, BorderLayout.WEST);
        root.add(formWrapper, BorderLayout.CENTER);

        // ─── Ações ──────────────────────────────────────────────────
        btnEntrar.addActionListener(e -> {
            String usuario = campoUsuario.getText().trim();
            String senha = new String(campoSenha.getPassword()).trim();

            if (usuario.isEmpty() || senha.isEmpty()) {
                mostrarErro("Preencha usuário e senha.");
                return;
            }

            AdministradorRepository administradorRepository = new AdministradorRepository();
            ClienteRepository clienteRepository = new ClienteRepository();

            if (administradorRepository.buscarPorSenha(senha)) {
                dispose();
                new TelaAdmPrincipal().setVisible(true);
                return;
            }

            ClienteEntity cliente = clienteRepository.buscarClientePorSenha(senha);
            if (cliente != null) {
                Sessao.setClienteLogado(cliente);
                dispose();
                new TelaMenuPrincipal().setVisible(true);
            } else {
                mostrarErro("Usuário ou senha incorretos.");
            }
        });

        btnCadastrar.addActionListener(e -> {
            dispose();
            new TelaCadastro().setVisible(true);
        });

        setVisible(true);
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro de Login", JOptionPane.ERROR_MESSAGE);
    }
}
