package com.epicode.expensetracker.export;

import com.epicode.export.Exporter;
import com.epicode.export.ExporterFactory;
import com.epicode.export.CSVExporter;
import com.epicode.export.JSONExporter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExporterFactoryTest {

    @Test
    public void testGetCSVExporter() {
        Exporter exporter = ExporterFactory.getExporter("csv");
        assertTrue(exporter instanceof CSVExporter);
    }

    @Test
    public void testGetJSONExporter() {
        Exporter exporter = ExporterFactory.getExporter("json");
        assertTrue(exporter instanceof JSONExporter);
    }

    @Test
    public void testInvalidFormatThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> ExporterFactory.getExporter("pdf"));
    }
}
