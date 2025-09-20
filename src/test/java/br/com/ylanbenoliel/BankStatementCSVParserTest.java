package br.com.ylanbenoliel;

import br.com.ylanbenoliel.domain.BankTransaction;
import br.com.ylanbenoliel.interfaces.BankStatementParser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.Month;

public class BankStatementCSVParserTest {
    private final BankStatementParser statementParser = new BankStatementCSVParser();

    @Test
    public void shouldParseOneCorrectLine() throws Exception {
        final String line = "01-09-2024, -40, Posto";
        final BankTransaction result = statementParser.parseFrom(line);

        final BankTransaction expected = new BankTransaction(LocalDate.of(2024, Month.SEPTEMBER, 1)
                , -40, "Posto");

        final double tolerance = 0.0d;

        Assertions.assertEquals(result.getDate(), expected.getDate());
        Assertions.assertEquals(result.getAmount(), expected.getAmount(), tolerance);
        Assertions.assertEquals(result.getDescription(), expected.getDescription());

    }
}
