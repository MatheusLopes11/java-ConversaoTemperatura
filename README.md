# Conversor de Temperatura em Java

Projeto desenvolvido durante meus estudos de **Java** com o objetivo de praticar entrada de dados, operadores aritméticos, estruturas condicionais e formatação de saída utilizando a linguagem.

## Sobre este repositório

Este repositório faz parte da minha jornada de aprendizado em Java. Meu objetivo é documentar os principais exercícios e projetos desenvolvidos ao longo dos estudos, registrando minha evolução na linguagem e construindo um portfólio para oportunidades de estágio e desenvolvimento de software.

## Descrição

O programa realiza a conversão de temperaturas entre as escalas **Celsius** e **Fahrenheit** por meio de um menu interativo no console.

Após informar uma temperatura, o usuário escolhe a escala para a qual deseja realizar a conversão:

* Celsius → Fahrenheit
* Fahrenheit → Celsius

Ao final, o programa exibe a temperatura convertida com duas casas decimais. Caso seja informada uma opção diferente das disponíveis no menu, uma mensagem de **entrada inválida** é apresentada.

## Tecnologias e conceitos utilizados

* IntelliJ IDEA
* Java
* Scanner
* Locale
* Variáveis e tipos primitivos
* Operadores aritméticos
* Operador condicional (`? :`)
* `String.format()`
* Entrada e saída de dados
* Formatação de números com `System.out.printf()`

## Demonstração

<p align="center">
  <img src="images/capturaConversao1.jpg" alt="Conversão de Celsius para Fahrenheit" width="750">
</p>

<p align="center">
  <img src="images/capturaConversao2.jpg" alt="Conversão de Fahrenheit para Celsius" width="750">
</p>

<p align="center">
  <img src="images/capturaConversao3.jpg" alt="Mensagem de entrada inválida" width="750">
</p>

## Estrutura do projeto

```text
java-conversor-temperatura/
│
├── images/
│   ├── capturaConversao1.jpg
│   ├── capturaConversao2.jpg
│   └── capturaConversao3.jpg
│
├── Main.java
│
└── README.md
```

## Objetivo

Praticar conceitos fundamentais da linguagem Java, especialmente:

* leitura de dados utilizando a classe `Scanner`;
* utilização de operadores aritméticos;
* conversão entre escalas de temperatura;
* utilização do operador condicional ternário;
* formatação de saída utilizando `String.format()`;
* entrada e saída de dados no console.

## Aprendizados

Durante o desenvolvimento deste projeto, pratiquei:

* utilização da classe `Scanner`;
* configuração da localidade com `Locale`;
* manipulação de variáveis dos tipos `double` e `int`;
* aplicação das fórmulas de conversão entre Celsius e Fahrenheit;
* utilização do operador ternário para tomada de decisão;
* formatação de valores numéricos com duas casas decimais;
* organização básica de um programa em Java;
* boas práticas de entrada e saída de dados.

## Como executar

Clone este repositório:

```bash
git clone https://github.com/MatheusLopes11/java-conversor-temperatura.git
```

Acesse a pasta do projeto:

```bash
cd java-conversor-temperatura
```

Compile o programa:

```bash
javac Main.java
```

Execute:

```bash
java Main
```

## Autor

**Matheus Ferreira Lopes**

Estudante de Desenvolvimento de Software Multiplataforma (FATEC Diadema)
