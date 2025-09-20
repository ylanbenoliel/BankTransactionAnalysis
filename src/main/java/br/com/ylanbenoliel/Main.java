package br.com.ylanbenoliel;

import br.com.ylanbenoliel.interfaces.BankStatementParser;

import java.io.IOException;

public class Main {
    static void main(String[] args) throws IOException {
        final BankTransactionAnalyzerSimple bankTransactionAnalyzerSimple = new BankTransactionAnalyzerSimple();
        final BankStatementParser bankStatementParser = new BankStatementCSVParser();

        bankTransactionAnalyzerSimple.analyze(args[0], bankStatementParser);
    }
}
