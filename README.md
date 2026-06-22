# GR's Street 👟

Sistema desktop de e-commerce de tênis desenvolvido em Java, com interface gráfica Swing, persistência via Hibernate e banco de dados MySQL.
📚 Curso: Engenharia de Software
---

## 📋 Sobre o Projeto

O **GR's Street** é um sistema de loja virtual de tênis desenvolvido como projeto mensal acadêmico. Permite que clientes naveguem por produtos, montem seu carrinho, escolham o método de entrega e finalizem o pagamento — tudo dentro de uma interface desktop moderna e responsiva.

O sistema conta também com um painel administrativo completo para gerenciamento de clientes, produtos e administradores.

---

## 🚀 Funcionalidades

### Cliente
- Cadastro com busca automática de endereço via **ViaCEP**
- Login com sessão persistente
- Listagem de produtos com imagens, preços e controle de estoque
- Carrinho de compras com adição, remoção e cálculo de desconto
- Fluxo de checkout: carrinho → entrega → pagamento
- Três métodos de envio: Retirada, Frete Normal e Frete Expresso
- Três formas de pagamento: PIX (5% desconto), Débito (5% desconto) e Cartão de Crédito (parcelamento em até 12x)
- Tela de suporte ao cliente com informações de contato
- Tela de segurança e privacidade (LGPD)

### Administrador
- Painel de controle separado
- CRUD completo de Clientes
- CRUD completo de Produtos
- CRUD completo de Administradores

---

## 🏗️ Arquitetura

O projeto segue o padrão **MVC (Model-View-Controller)** com separação clara de responsabilidades:

```
src/main/java/org/grsstreet/
├── model/          → Entidades JPA (Cliente, Produto, Carrinho, Endereço...)
├── repository/     → Acesso ao banco de dados via Hibernate
├── service/        → Regras de negócio (carrinho, pagamento, produtos)
├── session/        → Gerenciamento de sessão do usuário logado
└── view/
    ├── screens/    → Telas do cliente (Login, Produtos, Carrinho, Pagamento...)
    ├── adm/        → Painel administrativo
    └── ui/         → UITheme: tema visual centralizado
```

---

## 🛠️ Tecnologias

| Tecnologia | Versão | Uso |
|---|---|---|
| Java | 17+ | Linguagem principal |
| Java Swing | — | Interface gráfica desktop |
| Hibernate ORM | 5.6.9 | Persistência e mapeamento objeto-relacional |
| MySQL | 8.0 | Banco de dados relacional |
| MySQL Connector/J | 8.0.33 | Driver JDBC |
| JPA API | 2.2 | Anotações de mapeamento |
| ViaCEP API | — | Busca de endereço por CEP |
| org.json | 20230618 | Parse de resposta JSON do ViaCEP |
| Maven | — | Gerenciamento de dependências |

---

## ⚙️ Como Executar

### Pré-requisitos
- Java 17 ou superior
- MySQL 8.0 rodando localmente
- Maven instalado

### Configuração do banco

1. Crie o banco de dados no MySQL:
```sql
CREATE DATABASE GRs_street;
```

2. Ajuste as credenciais em `src/main/resources/hibernate.cfg.xml`:
```xml
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/GRs_street</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">sua_senha</property>
```

### Executando

```bash
# Clonar o repositório
git clone https://github.com/seu-usuario/grs-street.git

# Entrar na pasta
cd Projeto-Mensal-V5

# Compilar e executar
mvn compile exec:java -Dexec.mainClass="org.grsstreet.Main"
```

Ou simplesmente abra no **IntelliJ IDEA** e rode a classe `Main.java`.

### Credenciais padrão (geradas na primeira execução)

| Tipo | Senha |
|---|---|
| Cliente | 123 |
| Administrador | adm |

---

## 📁 Estrutura de Pastas

```
Projeto-Mensal-V5/
├── src/
│   └── main/
│       ├── java/org/grsstreet/
│       │   ├── Main.java
│       │   ├── model/
│       │   ├── repository/
│       │   ├── service/
│       │   ├── session/
│       │   └── view/
│       │       ├── screens/
│       │       ├── adm/
│       │       └── ui/
│       └── resources/
│           ├── hibernate.cfg.xml
│           └── Imagens/
├── pom.xml
└── README.md
```

---

## 👨‍💻 Autores

Gabriel Murbak Scarabelot

Rafael Carlos Scarabelot