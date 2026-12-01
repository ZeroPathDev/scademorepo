package com.northwind.ledger.reporting;

import com.google.common.collect.ImmutableList;
import com.northwind.contracts.ledger.StatementLine;
import java.io.IOException;
import java.io.Writer;
import java.util.List;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.text.StringEscapeUtils;

public class StatementExporter {
  public void export(List<StatementLine> lines, Writer out) throws IOException {
    try (CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT.withHeader("account", "memo", "amount"))) {
      for (StatementLine line : ImmutableList.copyOf(lines)) {
        printer.printRecord(line.accountId(), StringEscapeUtils.escapeCsv(line.memo()), line.amount());
      }
    }
  }
}
