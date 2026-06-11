# Sistema de Resposta Inteligente - Aula1

## 📋 Descrição

Este é um programa **Java** que simula um sistema de chatbot inteligente. O programa recebe frases do usuário e classifica as respostas baseado em palavras-chave específicas relacionadas a três departamentos:

- **Logística** (endereço, CEP, loja, buscar, retirada)
- **Financeiro** (pagamento, valor, cobrado, cartão)
- **Produção** (pedido, calça, produção, tamanho)

O sistema atribui "pesos" (pontuações) para cada departamento conforme as palavras-chave encontradas na frase, e retorna a resposta mais relevante. O usuário pode fazer múltiplas perguntas em um loop contínuo até escolher sair.

---

## 🛠️ Tecnologias Necessárias

Para rodar este código no seu PC, você precisa ter instalado:

### 1. **Java Development Kit (JDK)** 
- **Versão Mínima:** Java 8 ou superior
- **Download:** [www.oracle.com/java/technologies/downloads/](https://www.oracle.com/java/technologies/downloads/)
- **Alternativa:** Você pode usar OpenJDK (gratuito)

### 2. **Git** (Opcional, para versionamento)
- **Download:** [git-scm.com](https://git-scm.com)

---

## 📦 Como Instalar o Java

### Windows:
1. Acesse [oracle.com](https://www.oracle.com/java/technologies/downloads/)
2. Baixe o **JDK 21** (ou versão mais recente)
3. Execute o instalador e siga as instruções
4. Abra o **PowerShell** e verifique:
   ```powershell
   java -version
   ```

Se aparecer a versão do Java, está instalado corretamente.

---

## 🚀 Como Executar

### **Opção 1: Compilar e Executar via Terminal**

1. Abra o **PowerShell** e navegue até a pasta do projeto:
   ```powershell
   cd C:\Users\RIAN.NOTEFAFAZLY\IdeaProjects\untitled
   ```

2. Compile o arquivo Java:
   ```powershell
   javac src\Aula1.java
   ```

3. Execute o programa:
   ```powershell
   java -cp src Aula1
   ```

### **Opção 2: Usar uma IDE (Recomendado)**

- **IntelliJ IDEA** (já detecta e compila automaticamente)
- **Eclipse** ou **VS Code** com extensão Java

---

## 💡 Como o Código Funciona

### **Fluxo Principal:**

1. **Inicialização:** O programa cria um Scanner para ler entrada do usuário
2. **Loop:** Um `while` contínuo pergunta se o usuário deseja fazer uma pergunta
3. **Leitura de Entrada:** Lê a frase digitada pelo usuário
4. **Análise:** Calcula o "peso" para cada departamento:
   - Procura por palavras-chave em cada categoria
   - Conta quantas palavras-chave foram encontradas
5. **Resposta:** Compara os pesos e retorna a resposta do departamento com maior peso
6. **Repetição:** Pergunta se o usuário deseja continuar

### **Função `calcularPeso()`:**
```
- Recebe uma frase e uma lista de palavras-chave
- Converte a frase para minúsculas
- Verifica quantas palavras-chave aparecem na frase
- Retorna o total (peso)
```

### **Exemplo de Uso:**

```
digite a frase
Qual é o endereço de vocês?
Resposta: Nosso endereço é Rua X, nº Y...
Deseja fazer outra pergunta? (sim/não)
sim
digite a frase
Qual é o status do meu pedido?
Resposta: Seu pedido está em produção.
Deseja fazer outra pergunta? (sim/não)
não
Fim da conversa!
```

---

## 📝 Estrutura do Projeto

```
untitled/
├── src/
│   └── Aula1.java          # Código principal
├── untitled.iml            # Configuração IDE
└── README.md               # Este arquivo
```

---

## 🔧 Troubleshooting

### Erro: "java: command not found"
- **Solução:** Instale o JDK e adicione ao PATH do Windows

### Erro: "classpath not found"
- **Solução:** Certifique-se de estar na pasta correta e use `-cp src` no comando

### Erro: "cannot find symbol"
- **Solução:** Verifique se o arquivo está em `src/Aula1.java`

---

## 📚 Conceitos Utilizados

- **Scanner:** Leitura de entrada do usuário
- **String:** Manipulação de texto
- **Arrays:** Armazenar palavras-chave
- **Loops:** Repetição do programa (while)
- **Condicionais:** If/else para classificação
- **Funções/Métodos:** Organização e reutilização de código

---

## 👨‍💻 Autor

Desenvolvido para fins educacionais na Aula 1.

---

## 📄 Licença

Código aberto para estudo e modificação.

