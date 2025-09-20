package br.com.ylanbenoliel.interfaces;

import br.com.ylanbenoliel.domain.BankTransaction;

import java.util.List;

public interface BankStatementParser {
    BankTransaction parseFrom(String line);

    List<BankTransaction> parseLinesFrom(List<String> lines);
}
