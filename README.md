# 📦 Sistema de Catálogo de Produtos e Simulação de Pedidos

Este projeto consiste no desenvolvimento de um sistema simples baseado em **microsserviços** utilizando o ecossistema **Spring**. Ele foi dividido em múltiplos módulos, cada um com sua responsabilidade, promovendo **baixo acoplamento** e **alta coesão**.

---

## 🧠 Objetivos de Aprendizado

Durante a construção deste sistema, foram trabalhados os seguintes conceitos:

### ✅ Arquitetura de Microsserviços
- Divisão do sistema em serviços independentes: `produtos`, `pedidos`, `gateway`, `eureka-server`.
- Cada serviço possui seu próprio contexto, responsabilidades, porta e configuração.

### ✅ Spring Boot Multi-Módulo (Maven)
- Criação de um projeto pai (`nttdata`) com submódulos representando cada microsserviço.
- Configuração compartilhada e reutilização de dependências via `dependencyManagement`.

### ✅ Spring Cloud e Eureka Server
- Utilização do **Eureka Server** como Service Discovery para registro e descoberta automática dos serviços.
- Cada microsserviço se registra dinamicamente no Eureka, eliminando a necessidade de configuração estática de IPs e portas.

### ✅ Spring Cloud Gateway
- Implementação de um **API Gateway** para centralizar o roteamento de requisições aos microsserviços.
- O gateway roteia chamadas com base no nome do serviço (descoberto via Eureka), abstraindo os detalhes de rede do cliente.

### ✅ Banco de Dados em Memória com H2
- Persistência dos dados do microsserviço de `produtos` em banco H2.
- Simulação de pedidos sem necessidade de persistência (dados apenas em memória).

### ✅ Boas Práticas com Spring
- Organização das camadas: `controller`, `service`, `repository`, `entity`.
- Uso de `DTOs` (Data Transfer Objects) para abstração de dados.
- Configuração de portas, perfis e discovery via `application.properties`.

