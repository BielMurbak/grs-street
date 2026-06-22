package org.grsstreet.view.screens;

import org.grsstreet.model.address.EnderecoEntity;
import org.grsstreet.model.enums.TipoPessoa;
import org.grsstreet.model.user.ClienteEntity;
import org.grsstreet.model.user.PessoaEntity;
import org.grsstreet.repository.ClienteRepository;
import org.grsstreet.repository.EnderecoRepository;
import org.grsstreet.repository.PessoaRepository;
import org.grsstreet.view.ui.UITheme;
import org.json.JSONObject;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Tela de cadastro de novos clientes no sistema GR's Street.
 */
public class TelaCadastro extends JFrame {

    private JTextField nomeField;
    private JTextField cpfField;
    private JTextField nascimentoField;
    private JTextField cepField;
    private JPasswordField senhaField;
    private JPasswordField repetirSenhaField;

    public TelaCadastro() {
        UITheme.configureFrame(this, "GR's Street — Cadastro");

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_PRIMARY);
        setContentPane(root);

        // ─── Header ─────────────────────────────────────────────────
        root.add(UITheme.createHeader("Criar Conta"), BorderLayout.NORTH);

        // ─── Formulário centralizado ─────────────────────────────────
        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(UITheme.BG_PRIMARY);

        JPanel card = UITheme.createCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(520, 580));

        JLabel titulo = UITheme.createSectionTitle("Crie sua conta");
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titulo);

        JLabel sub = UITheme.createBodyLabel("Preencha seus dados para começar a comprar");
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(sub);
        card.add(Box.createVerticalStrut(24));

        // ─── Campos ──────────────────────────────────────────────────
        nomeField = UITheme.createTextField();
        cpfField = UITheme.createTextField();
        nascimentoField = UITheme.createTextField();
        cepField = UITheme.createTextField();
        senhaField = UITheme.createPasswordField();
        repetirSenhaField = UITheme.createPasswordField();

        // Grid de campos em duas colunas
        JPanel grid = new JPanel(new GridLayout(0, 2, 18, 0));
        grid.setOpaque(false);
        grid.setAlignmentX(Component.LEFT_ALIGNMENT);
        grid.setMaximumSize(new Dimension(Short.MAX_VALUE, 300));

        grid.add(UITheme.createFieldPanel("Nome Completo", nomeField));
        grid.add(UITheme.createFieldPanel("CPF", cpfField));
        grid.add(UITheme.createFieldPanel("Data de Nascimento (yyyy/MM/dd)", nascimentoField));
        grid.add(UITheme.createFieldPanel("CEP (xxxxx-xxx)", cepField));
        grid.add(UITheme.createFieldPanel("Senha", senhaField));
        grid.add(UITheme.createFieldPanel("Confirmar Senha", repetirSenhaField));

        card.add(grid);
        card.add(Box.createVerticalStrut(10));

        // ─── Botões ───────────────────────────────────────────────────
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        painelBotoes.setOpaque(false);
        painelBotoes.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnCadastrar = UITheme.createPrimaryButton("Criar Conta");
        btnCadastrar.setPreferredSize(new Dimension(200, UITheme.BTN_HEIGHT));

        JButton btnVoltar = UITheme.createSecondaryButton("Voltar ao Login");
        btnVoltar.setPreferredSize(new Dimension(180, UITheme.BTN_HEIGHT));

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(Box.createHorizontalStrut(12));
        painelBotoes.add(btnVoltar);
        card.add(painelBotoes);

        center.add(card);
        root.add(center, BorderLayout.CENTER);
        root.add(UITheme.createFooter(), BorderLayout.SOUTH);

        // ─── Ações ───────────────────────────────────────────────────
        btnCadastrar.addActionListener(e -> cadastrarCliente());
        btnVoltar.addActionListener(e -> {
            dispose();
            new TelaLogin().setVisible(true);
        });

        setVisible(true);
    }

    private void cadastrarCliente() {
        String nome = nomeField.getText().trim();
        String cpf = cpfField.getText().trim();
        String nascimentoStr = nascimentoField.getText().trim();
        String cep = cepField.getText().trim();
        String senha = new String(senhaField.getPassword()).trim();
        String repetirSenha = new String(repetirSenhaField.getPassword()).trim();

        if (nome.isEmpty() || cpf.isEmpty() || nascimentoStr.isEmpty() || cep.isEmpty()
                || senha.isEmpty() || repetirSenha.isEmpty()) {
            mostrarErro("Preencha todos os campos.");
            return;
        }

        if (!senha.equals(repetirSenha)) {
            mostrarErro("As senhas não coincidem.");
            return;
        }

        LocalDate nascimento;
        try {
            nascimento = LocalDate.parse(nascimentoStr, DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        } catch (Exception e) {
            mostrarErro("Data de nascimento inválida. Use o formato: yyyy/MM/dd");
            return;
        }

        JSONObject enderecoDados;
        try {
            enderecoDados = buscarEnderecoPorCep(cep);
        } catch (Exception e) {
            mostrarErro("CEP inválido ou sem conexão com a internet.");
            return;
        }

        if (enderecoDados == null || enderecoDados.has("erro")) {
            mostrarErro("CEP não encontrado.");
            return;
        }

        try {
            EnderecoEntity endereco = new EnderecoEntity();
            endereco.setCep(cep);
            endereco.setRua(enderecoDados.optString("logradouro", ""));
            endereco.setBairro(enderecoDados.optString("bairro", ""));
            endereco.setMunicipio(enderecoDados.optString("localidade", ""));
            endereco.setEstado(enderecoDados.optString("uf", ""));

            EnderecoRepository enderecoRepository = new EnderecoRepository();
            enderecoRepository.salvar(endereco);

            PessoaEntity pessoa = new PessoaEntity();
            pessoa.setNome(nome);
            pessoa.setCpf(cpf);
            pessoa.setDataDeNascimento(nascimento);
            pessoa.setTipo(TipoPessoa.CLIENTE);

            PessoaRepository pessoaRepository = new PessoaRepository();
            pessoaRepository.salvar(pessoa);

            ClienteEntity cliente = new ClienteEntity();
            cliente.setPessoa(pessoa);
            cliente.setSenha(senha);
            cliente.setEnderecoEntity(endereco);

            ClienteRepository clienteRepository = new ClienteRepository();
            clienteRepository.salvar(cliente);

            JOptionPane.showMessageDialog(this, "Conta criada com sucesso!", "Bem-vindo!", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new TelaLogin().setVisible(true);

        } catch (Exception e) {
            mostrarErro("Erro ao cadastrar: " + e.getMessage());
        }
    }

    private JSONObject buscarEnderecoPorCep(String cep) throws Exception {
        String cepLimpo = cep.replaceAll("[^0-9]", "");
        URL url = new URL("https://viacep.com.br/ws/" + cepLimpo + "/json/");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) sb.append(line);
            return new JSONObject(sb.toString());
        }
    }

    private void mostrarErro(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Erro no Cadastro", JOptionPane.ERROR_MESSAGE);
    }
}
