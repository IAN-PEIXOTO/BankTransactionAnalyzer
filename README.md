# BankTransactionAnalyzer

Projeto de estudo em Java a partir do livro *Desenvolvimento Real de Software*. Ele lê um extrato bancário em CSV.

No exercício 1, a classe `BankTransactionAnalyzerSimple` lê o arquivo e soma as transações de janeiro. No exercício 2, comecei o `BankStatementCSVParser`, que transforma cada linha do CSV em um objeto de transação. Esse ainda não terminei.

Uso Java e Maven.

## Como rodar o exercício 1

Coloque um arquivo CSV em `src/main/resources/`. Cada linha precisa estar no formato `data,valor,descricao`, com a data em `dd-MM-yyyy`. Depois compile e rode passando o nome do arquivo:

```sh
mvn compile
java -cp target/classes ian.rwsd.ex1.BankTransactionAnalyzerSimple transactions.csv
```

Estou seguindo os capítulos do livro. Quando terminar o parser do exercício 2, vou adicionar testes.
