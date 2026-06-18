# 🏨 Hotel Management System

<p align="left">
  <a href="https://java.com/"><img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"></a>
  <a href="https://openjfx.io/"><img src="https://img.shields.io/badge/JavaFX-0073ECE?style=for-the-badge&logo=java&logoColor=white" alt="JavaFX"></a>
  <a href="https://www.postgresql.org/"><img src="https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL"></a>
  <a href="https://maven.apache.org/"><img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white" alt="Maven"></a>
</p>

> 💻 **Solução Desktop de Alto Nível** para gestão hoteleira, projetada sob a arquitetura **MVC (Model-View-Controller)**. O sistema unifica o controle de hóspedes, a dinâmica de ocupação dos quartos e a persistência de dados em ambiente corporativo relacional.

---

### ⚡ Recursos Estratégicos & Engenharia do Sistema

#### 📊 Dashboard Inteligente (Analytics)
* **Gráficos em Tempo Real:** Integração de um `PieChart` nativo que mapeia a base de dados instantaneamente para renderizar a ocupação atual do hotel.
* **UI/UX Fluida:** Cards estilizados com sombras e efeitos CSS que exibem contadores numéricos sincronizados com as movimentações do banco.

#### 🔒 Camada de Regras de Negócio & Segurança
* **Controle Anti-Overbooking:** Algoritmos que validam o status do quarto no ato do Check-In, impedindo duplicidade de alocações.
* **Validação de Período:** Customização do componente `DatePicker` para congelar células de datas passadas, anulando erros operacionais retroativos.
* **Preços Automatizados:** Motor financeiro que calcula o montante de diárias de forma automática durante o fluxo de Check-Out.

#### 📄 Relatórios Avançados (Engine iText)
* **Documentação em PDF:** Módulo acoplado para emitir faturas hoteleiras profissionais com formatação limpa e tipografia customizada.
* **Integração Desktop:** Disparo automático da API nativa do Sistema Operacional para abrir e exibir o recibo em PDF na tela logo após a geração.

#### 🚨 Tratamento de Exceções & Sanitização
* **Alertas Gráficos:** Captura e tratamento de dados inconsistentes na camada gráfica (`Alert`), barrando erros de sintaxe (como e-mails inválidos ou CPFs incompletos) antes do envio para o banco.

---

### 🛠️ Core Tecnológico

* **Back-End:** Java 17 (JDK)
* **Front-End:** JavaFX 17 + Scene Builder (FXML)
* **Estilização:** CSS Customizado (Temas e Sombras)
* **Persistência:** PostgreSQL (Driver JDBC 42.7.2)
* **Document Engine:** iText PDF Framework (v5.5.13.3)
* **Build Tool:** Apache Maven

---

### 📂 Arquitetura do Projeto

```text
📂 src/main/java/com/hotel/
 ├── 🚀 MainApp.java                 # Ponto de entrada e carregamento da UI
 │
 ├── 🎮 controller/                  # Lógica de Controle da Interface (UI)
 │    ├── DashboardController.java
 │    └── ReservationController.java
 │
 ├── 💾 dao/                         # Camada de Persistência (Data Access Object)
 │    ├── GuestDAOImpl.java
 │    └── RoomDAOImpl.java
 │
 ├── 📦 model/                       # Classes de Entidade (Modelos de Dados)
 │    ├── Guest.java
 │    └── Room.java
 │
 └── ⚙️ services/                    # Motores de Regras de Negócio
      └── ReservationService.java