# 🚢 Sistema de Gestão de Fretes

Sistema de gerenciamento de cargas desenvolvido em **Java puro**, sem frameworks externos. Projeto criado com foco em demonstrar os pilares de **Orientação a Objetos (POO)**: abstração, herança, polimorfismo e encapsulamento.

---

## 📌 Sobre o Projeto

O Sistema de Gestão de Fretes simula o funcionamento de um porto que recebe diferentes tipos de mercadorias — eletrônicos e perecíveis — e gera relatórios com informações de despacho, segurança e valor do frete de cada carga.

---

## 🚀 Funcionalidades

- ✅ Cadastro de mercadorias eletrônicas e perecíveis
- ✅ Cálculo de frete específico por tipo de mercadoria
- ✅ Despacho com instruções adequadas para cada categoria
- ✅ Verificação de segurança por tipo de carga
- ✅ Geração de relatório completo das cargas no porto

---

## 🏗️ Arquitetura

O projeto é organizado em camadas com responsabilidades bem definidas:

```
src/
├── abstracts/
│   └── Mercadoria.java        → Classe base abstrata com dados e comportamentos comuns
├── interfaces/
│   └── Transportavel.java     → Contrato para qualquer mercadoria transportável
├── model/
│   ├── Eletronico.java        → Mercadoria eletrônica com regras específicas
│   └── Perecivel.java         → Mercadoria perecível com regras específicas
├── service/
│   └── Porto.java             → Gerencia e opera as cargas
└── Main.java                  → Ponto de entrada da aplicação
```

---

## 🧠 Conceitos Aplicados

- **Abstração** — interface `Transportavel` e classe abstrata `Mercadoria`
- **Herança** — `Eletronico` e `Perecivel` estendem `Mercadoria`
- **Polimorfismo** — `Porto` trata todas as cargas como `Transportavel`
- **Encapsulamento** — atributos protegidos acessados via métodos
- **instanceof** — verificação de tipo em tempo de execução
- **Override** — comportamentos específicos por tipo de mercadoria
- **ArrayList** — coleção para armazenar as cargas do porto

---

## ⚙️ Regras de Negócio

- Frete de eletrônicos: `(pesoKg × 10) + 50`
- Frete de perecíveis: `pesoKg × 25`
- Eletrônicos são embalados em plástico bolha antes do envio
- Perecíveis são colocados em container refrigerado
- Todo relatório exibe: despacho, verificação de segurança, descrição e valor do frete

---

## ▶️ Como Rodar

**Pré-requisitos:** Java 17 ou superior instalado.

```bash
# Clone o repositório
git clone https://github.com/diegoassuncao07/SistemaDeGestaoDeFretes.git

# Acesse a pasta
cd SistemaDeGestaoDeFretes

# Compile
javac -d out src/**/*.java src/Main.java

# Execute
java -cp out Main
```

Ou simplesmente abra o projeto no **IntelliJ IDEA** e rode a classe `Main`.

---

## ⚠️ Limitações Conhecidas

- Os dados são fixos no código — não há entrada do usuário via terminal.
- Não há persistência de dados.

---


## 👨‍💻 Autor

Desenvolvido por **Diego** como projeto de estudo dos pilares de POO durante o curso de Análise e Desenvolvimento de Sistemas.
