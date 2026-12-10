<div align="center">
 
# ☕ Linguagem de Programação I em Java

**Material de aula: conteúdo, exemplos de código e exercícios**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Aulas](https://img.shields.io/badge/Aulas-6-blue?style=for-the-badge)
![Markdown](https://img.shields.io/badge/Material-Markdown-083fa1?style=for-the-badge&logo=markdown&logoColor=white)

</div>

---

## 📑 Sumário

| # | Aula | Tema |
|:-:|------|------|
| 1 | [Apresentação da disciplina](#-aula-1--apresentação-da-disciplina) | Ementa, avaliação e bibliografia |
| 2 | [Paradigmas e introdução ao Java](#-aula-2--paradigmas-de-programação-e-introdução-ao-java) | Paradigmas, JDK e JVM |
| 3 | [Introdução à sintaxe Java](#️-aula-3--introdução-à-sintaxe-java) | Primeiro programa e `Scanner` |
| 4 | [Condicionais I e II](#-aula-4--condicionais-i-e-ii) | `if`, `else`, `switch` |
| 5 | [Laços de repetição](#-aula-5--laços-de-repetição) | `while`, `for`, `do while` |
| 6 | [Arrays I](#-aula-6--arrays-i) | Vetores, índices, preenchimento e aplicações |

---

## 📘 Aula 1 — Apresentação da disciplina

Apresentação do programa de **Linguagem de Programação I**, com visão geral do conteúdo distribuído em **três unidades**: introdução ao Java, orientação a objetos, coleções, interface gráfica e manipulação de arquivos.

**O que será apresentado**

- 📋 Ementa e objetivos
- 🎯 Habilidades a desenvolver
- ⏱️ Carga horária
- 🧭 Metodologia
- ✅ Critérios de avaliação
- 📚 Bibliografia

---

## 🧩 Aula 2 — Paradigmas de programação e introdução ao Java

Estudo dos paradigmas de programação e das formas como cada um organiza a solução de problemas. Introdução à história e à portabilidade do Java.

**Paradigmas estudados**

`Imperativo` · `Procedural` · `Estruturado` · `Declarativo` · `Orientado a objetos`

**Tópicos**

- 🕰️ História e portabilidade da linguagem Java
- 🔀 Diferenças em relação a C
- ⚙️ Papel do **JDK** e da **JVM** na compilação e execução dos programas

---

## ✍️ Aula 3 — Introdução à sintaxe Java

Estudo das regras básicas da linguagem e da estrutura do primeiro programa.

**Convenções de nomes**

| Convenção | Usada em | Exemplo |
|-----------|----------|---------|
| `camelCase` | variáveis e métodos | `notaFinal`, `calcularMedia()` |
| `PascalCase` | classes | `IntroducaoSintaxe` |

**Entrada de dados com `Scanner`**

- Importação da classe
- Criação do objeto leitor com `new`
- Uso de `System.in`
- Métodos de leitura de textos e números

```java
import java.util.Scanner;

public class Exemplo {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        String nome = leitor.nextLine();
        System.out.println("Olá, " + nome + "!");
    }
}
```

---

## 🔀 Aula 4 — Condicionais I e II

Estudo das estruturas de decisão em Java para construir programas que executam ações de acordo com condições. A aula apresenta comparações, combinação de condições e decisões simples, compostas e encadeadas, com exemplos, questões para discussão e exercícios de dificuldade progressiva.

**Conteúdo programático**

- Operadores relacionais: `>`, `<`, `>=`, `<=`, `==` e `!=`.
- Diferença entre atribuição (`=`) e comparação (`==`).
- Operadores lógicos: `&&`, `||` e `!`.
- Estruturas `if`, `if/else` e `else if`.
- Condicionais aninhadas e seleção com `switch`.
- Comparação de textos com `equals()`.
- Entrada de dados com `Scanner` aplicada à tomada de decisões.

**Atividades desenvolvidas**

Três questões para discussão durante Condicionais I e uma lista com 16 questões, divididas em duas fases: questões 1 a 7 de nível iniciante e questões 8 a 16 com maior dificuldade.

---

## 🔁 Aula 5 — Laços de repetição

Estudo das estruturas de repetição em Java, relacionando a condição de continuidade à execução dos blocos de código. Os exemplos trabalham variáveis de controle, contadores, acumuladores, validação de entradas e laços aninhados, incentivando a leitura do código e a previsão dos resultados.

**Conteúdo programático**

- Estrutura `while`: teste da condição antes da execução.
- Estrutura `do while`: execução do bloco antes do teste da condição.
- Estrutura `for`: inicialização, condição e atualização da variável de controle.
- Contadores e acumuladores.
- Leitura repetida de dados e encerramento por sentinela.
- Validação de entradas e construção de menus.
- Laços aninhados: `for` dentro de `for`.

**Exemplos desenvolvidos**

Leitura de notas até um valor de encerramento, cálculo de média, validação de acesso com limite de tentativas e geração de tabuadas utilizando laços aninhados.

---

## 📦 Aula 6 — Arrays I

Introdução aos arrays unidimensionais, também chamados de vetores, para armazenar uma quantidade fixa de elementos do mesmo tipo. A aula apresenta a declaração, a criação e a inicialização de arrays, o acesso e a alteração por índices e o preenchimento com `Scanner`, integrando o conteúdo aos laços de repetição estudados anteriormente.

**Conteúdo programático**

- Conceito de array e sua utilidade.
- Declaração, criação com `new` e inicialização com valores.
- Índices iniciados em zero: acesso e alteração dos elementos.
- Quantidade de elementos com o atributo `length`.
- Identificação do último índice válido: `length - 1`.
- Preenchimento de arrays com `Scanner`.
- Percurso e apresentação dos elementos com laços de repetição.
- Aplicações com notas, médias, contagens e comparação de valores.

**Atividades desenvolvidas**

Lista com 12 exercícios: quatro fáceis, quatro intermediários e quatro mais difíceis. As questões abordam acesso e alteração de elementos, cadastro de nomes, médias, pares e ímpares, percurso inverso, maior e menor valor, busca, desempenho da turma e controle de estoque.

O exercício contextualizado do ENEM utiliza cinco arrays com notas fictícias de dez estudantes: Linguagens e Códigos, Ciências Humanas, Ciências da Natureza, Matemática e Redação. O mesmo índice identifica o estudante em todas as áreas. A atividade propõe calcular a média simples individual, identificar a maior média, calcular a média geral da turma e contar quantos estudantes obtiveram média igual ou superior a 700 pontos, considerando pesos iguais para as cinco notas.
