package com.epicode.export;

import com.epicode.model.Expense;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;


public class CSVExporter implements Exporter {

    private static final String HEADER = "Description,Amount,Date,Category";

    @Override
    public void export(List<Expense> expenses, String path) throws IOException {
        if (expenses == null || path == null || path.isBlank()) {
            throw new IllegalArgumentException("Expenses or path is null.");
        }

        File file = new File(path);
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(HEADER);
            writer.newLine();

            for (Expense e : expenses) {
                String line = String.format("\"%s\",%.2f,%s,\"%s\"",
                        escape(e.getDescription()),
                        e.getAmount(),
                        e.getDate(),
                        escape(e.getCategory().getName()));
                writer.write(line);
                writer.newLine();
            }
            writer.flush();
        }
    }

    private String escape(String input) {
        return input == null ? "" : input.replace("\"", "\"\"").trim();
    }
}