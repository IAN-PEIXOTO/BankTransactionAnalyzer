// pacote: a "pasta lógica" onde esta classe mora (bate com a pasta ian/rwsd/ex1)
package ian.rwsd.ex1;

// anotação do IntelliJ que avisa que o array de argumentos não pode ser nulo
import org.jetbrains.annotations.NotNull;
// exceção lançada quando dá erro ao ler ou escrever arquivo
import java.io.IOException;
// classe com métodos prontos para ler e escrever arquivos
import java.nio.file.Files;
// representa o caminho de um arquivo no computador
import java.nio.file.Path;
// cria um Path a partir de um texto
import java.nio.file.Paths;
// data sem hora (ano, mês e dia)
import java.time.LocalDate;
// enumeração com os 12 meses (JANUARY, FEBRUARY, ...)
import java.time.Month;
// converte texto em data seguindo um padrão
import java.time.format.DateTimeFormatter;
// lista de elementos em ordem
import java.util.List;

// declara a classe pública; o nome precisa ser igual ao nome do arquivo
public class BankTransactionAnalyzerSimple {
        // constante com a pasta onde ficam os arquivos de dados (relativa à pasta do projeto)
        private static final String RESOURCES = "src/main/resources/";
        // main é o ponto de entrada do programa; args traz os argumentos passados ao rodar; throws IOException avisa que pode dar erro de leitura
        public static void main(final String @NotNull [] args) throws IOException {

            // monta o caminho do arquivo juntando a pasta e o nome recebido em args[0]
            final Path path = Paths.get(RESOURCES + args[0]);
            // lê o arquivo inteiro e guarda cada linha como um texto dentro de uma lista
            final List<String> lines = Files.readAllLines(path);
            // acumulador do total; começa em zero (o d indica que é double)
            double total = 0d;
            // define como a data está escrita no arquivo: dia-mês-ano
            final DateTimeFormatter DATE_PATTERN = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            // repete o bloco abaixo para cada linha da lista
            for (final String line : lines) {
                // quebra a linha nas vírgulas, formando um array com uma posição por coluna
                final String[] columns = line.split(",");
                // converte o texto da coluna 0 (a data) em um LocalDate
                final LocalDate date = LocalDate.parse(columns[0], DATE_PATTERN);
                // só continua se o mês dessa data for janeiro
                if (date.getMonth() == Month.JANUARY){
                    // converte o texto da coluna 1 (o valor) em número
                    final double amount = Double.parseDouble(columns[1]);
                    // soma o valor ao total
                    total += amount;
                // fim do if
                }
            // fim do for
            }
            // mostra o resultado no console
            System.out.println("the total for all transactions of january is: " + total);
        // fim do main
        }
// fim da classe
}
