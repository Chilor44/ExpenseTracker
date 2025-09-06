package com.epicode.expensetracker.export;

import com.epicode.model.Category;
import com.epicode.model.Expense;
import com.epicode.export.Exporter;
import com.epicode.export.CSVExporter;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CSVExporterTest {

@Test
public void testExportCreatesCSVFile() throws IOException {
    File temp = File.createTempFile("test_expenses", ".csv");
    temp.deleteOnExit();

    List<Expense> expenses = List.of(
        new Expense("Book", 15.0, LocalDate.of(2025, 9, 1), new Category("Education"))
    );

    Exporter exporter = new CSVExporter();
    exporter.export(expenses, temp.getAbsolutePath());

    // DEBUG: Print file content
    String content = Files.readString(temp.toPath());
    System.out.println("[DEBUG] CSV Output:\n" + content);

    // Assertions
    assertTrue(content.contains("Book"), "Expected 'Book' to be in the CSV output.");

}

}
