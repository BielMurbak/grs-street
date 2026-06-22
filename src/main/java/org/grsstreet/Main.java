package org.grsstreet;

import org.grsstreet.model.address.EnderecoEntity;
import org.grsstreet.model.enums.TipoPessoa;
import org.grsstreet.model.enums.TipoProduto;
import org.grsstreet.model.product.ProdutoEntity;
import org.grsstreet.model.user.AdministradorEntity;
import org.grsstreet.model.user.ClienteEntity;
import org.grsstreet.model.user.PessoaEntity;
import org.grsstreet.view.screens.TelaLogin;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.exception.ConstraintViolationException;

import javax.swing.SwingUtilities;
import java.time.LocalDate;
import java.util.List;

/**
 * Classe principal da aplicação GR's Street.
 * Inicializa dados no banco e abre a tela de login.
 */
public class Main {

    public static void main(String[] args) {

        try {
            SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
            Session session = sessionFactory.openSession();
            session.beginTransaction();

            // Endereço e cliente iniciais
            EnderecoEntity endereco = new EnderecoEntity();
            endereco.setRua("Jacinto");
            endereco.setBairro("Morumbi");
            endereco.setMunicipio("Foz do Iguaçu");
            endereco.setCep("85850-111");
            endereco.setEstado("PR");

            PessoaEntity pessoaCliente = new PessoaEntity();
            pessoaCliente.setTipo(TipoPessoa.CLIENTE);
            pessoaCliente.setNome("biel");
            pessoaCliente.setCpf("279.641.580-40");
            pessoaCliente.setDataDeNascimento(LocalDate.of(2006, 7, 25));

            ClienteEntity cliente = new ClienteEntity();
            cliente.setSenha("123");
            cliente.setPessoa(pessoaCliente);
            cliente.setEnderecoEntity(endereco);

            // Administrador inicial
            PessoaEntity pessoaAdm = new PessoaEntity();
            pessoaAdm.setTipo(TipoPessoa.ADMINISTRADOR);
            pessoaAdm.setNome("adm");
            pessoaAdm.setCpf("093.777.222-01");
            pessoaAdm.setDataDeNascimento(LocalDate.of(2006, 7, 21));

            AdministradorEntity adm = new AdministradorEntity();
            adm.setSenha("adm");
            adm.setPessoaEntity(pessoaAdm);

            // Produtos iniciais
            List<ProdutoEntity> produtos = List.of(
                new ProdutoEntity(TipoProduto.TENIS, "Adidas SuperStar",          30, 499.99, "src/main/resources/Imagens/Adidas SuperStar.jpg"),
                new ProdutoEntity(TipoProduto.TENIS, "Nike AirForce 1",           40, 799.99, "src/main/resources/Imagens/Nike Air Force 1.jpg"),
                new ProdutoEntity(TipoProduto.TENIS, "Puma Smash V2",             10, 439.99, "src/main/resources/Imagens/Puma Smash V2.jpg"),
                new ProdutoEntity(TipoProduto.TENIS, "New Balance 550",           22, 799.99, "src/main/resources/Imagens/New Balance 550.jpg"),
                new ProdutoEntity(TipoProduto.TENIS, "Fila Fitness Tennis Club",  34, 349.99, "src/main/resources/Imagens/Fila Fitnnes Tennis Club.jpg"),
                new ProdutoEntity(TipoProduto.TENIS, "Adidas Campus 00s",         70, 699.99, "src/main/resources/Imagens/Adidas Campus 00s.jpg")
            );

            for (ProdutoEntity p : produtos) session.save(p);
            session.save(cliente);
            session.save(adm);

            session.getTransaction().commit();
            session.close();
            sessionFactory.close();

        } catch (ConstraintViolationException e) {
            System.err.println("Dados já cadastrados: " + e.getMessage());
        } catch (HibernateException e) {
            System.err.println("Erro ao acessar o banco de dados: " + e.getMessage());
        }

        // Inicializa a interface gráfica no Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new TelaLogin());
    }
}
