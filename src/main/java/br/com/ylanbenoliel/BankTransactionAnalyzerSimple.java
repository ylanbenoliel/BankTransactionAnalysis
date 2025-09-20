package br.com.ylanbenoliel;

import br.com.ylanbenoliel.domain.BankTransaction;
import br.com.ylanbenoliel.interfaces.BankStatementParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Month;
import java.util.List;

public class BankTransactionAnalyzerSimple {
    private final String RESOURCES = "src/main/resources/";
    private static final BankStatementCSVParser bankStatementCSVParser = new BankStatementCSVParser();

    public void analyze(final String fileName, final BankStatementParser bankStatementParser) throws IOException {
        final Path path = Paths.get(RESOURCES + fileName);
        final List<String> lines = Files.readAllLines(path);

        final List<BankTransaction> bankTransactions = bankStatementParser.parseLinesFrom(lines);
        final BankStatementProcessor bankStatementProcessor = new BankStatementProcessor(bankTransactions);
        collectSummary(bankStatementProcessor);
    }

    private static void collectSummary(final BankStatementProcessor bankStatementProcessor) {
        System.out.println("Total amount of transactions " + bankStatementProcessor
                .calculateTotalAmount());
        System.out.println("Total amount of transactions in january " + bankStatementProcessor
                .calculateTotalInMonth(Month.JANUARY));
        System.out.println("Total amount of transactions in february " + bankStatementProcessor
                .calculateTotalInMonth(Month.MARCH));
        System.out.println("Total amount of transactions for `Supermercado` " + bankStatementProcessor
                .calculateTotalForCategory("Supermercado"));
    }
}
