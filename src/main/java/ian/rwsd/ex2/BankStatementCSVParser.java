// pacote: a "pasta lógica" desta classe (bate com a pasta ian/rwsd/ex2)
package ian.rwsd.ex2;

// data sem hora (ano, mês e dia)
import java.time.LocalDate;
// converte texto em data seguindo um padrão
import java.time.format.DateTimeFormatter;
// implementação de lista que cresce conforme adicionamos itens
import java.util.ArrayList;
// lista de elementos em ordem
import java.util.List;

// classe com uma única tarefa: transformar linhas de texto CSV em objetos BankTransaction
public class BankStatementCSVParser {

    // padrão da data no arquivo (dia-mês-ano); static final porque é uma constante da classe
    private static final DateTimeFormatter DATE_PATTERN = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // converte UMA linha de texto em UMA transação; private porque só esta classe usa
    private BankTransaction parseFromCSV(final String Line) {
        // quebra a linha nas vírgulas, formando um array com uma posição por coluna
        final String[] column = Line.split(",");

        // converte o texto da coluna 0 em data
        final LocalDate date = LocalDate.parse(column[0], DATE_PATTERN);
        // converte o texto da coluna 0 em número (CONFERIR: a coluna 0 é a data; em que posição está o valor?)
        final double amount = Double.parseDouble(column[0]);
        // pega o texto da coluna 2 como descrição (não precisa converter)
        final String description = column[2];

        // cria a transação com os três dados e devolve
        return new BankTransaction(date, amount, description);
    // fim do método
    }

    // converte VÁRIAS linhas; public porque as outras classes chamam este método
    public List<BankTransaction> ParseLinesFromCSV(final List<String> lines) {
        // cria uma lista vazia para guardar as transações
        final List<BankTransaction> bankTransactions = new ArrayList<>();
        // repete o bloco abaixo para cada linha recebida
        for(final String line : lines){
            // converte a linha e adiciona a transação na lista
            bankTransactions.add(parseFromCSV(line));
        // fim do for
        }
        // devolve a lista pronta (o que se devolve é a lista, e não o nome da classe)
        return bankTransactions;
    // fim do método
    }

// fim da classe
}
