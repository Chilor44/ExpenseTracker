package com.epicode.export;

import com.epicode.model.Expense;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class JSONExporter implements Exporter {

    @Override
    public void export(List<Expense> expenses, String path) throws IOException {
        if (expenses == null) {
            throw new IllegalArgumentException("Expense list is null.");
        }
        if (path == null || path.isBlank()) {
            throw new IllegalArgumentException("Export path is null or empty.");
        }

        File file = new File(path);
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("[");
            writer.newLine();

            for (int i = 0; i < expenses.size(); i++) {
                Expense e = expenses.get(i);
                String json = String.format(
                        "  {\n" +
                        "    \"description\": \"%s\",\n" +
                        "    \"amount\": %.2f,\n" +
                        "    \"date\": \"%s\",\n" +
                        "    \"category\": \"%s\"\n" +
                        "  }",
                        escape(e.getDescription()),
                        e.getAmount(),
                        e.getDate(),
                        escape(e.getCategory().getName())
                );

                writer.write(json);
                if (i < expenses.size() - 1) {
                    writer.write(",");
                }
                writer.newLine();
            }

            writer.write("]");
        }
    }

    private String escape(String input) {
        if (input == null) return "";
        return input
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "")
                .replace("\r", "")
                .trim();
    }
}
