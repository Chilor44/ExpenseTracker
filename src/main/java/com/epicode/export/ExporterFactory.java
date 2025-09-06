package com.epicode.export;

public class ExporterFactory {

    /**
     * Returns an Exporter implementation based on the given format string.
     *
     * @param format The export format (e.g., "csv", "json").
     * @return An instance of Exporter.
     * @throws IllegalArgumentException If the format is unsupported or null.
     */
    public static Exporter getExporter(String format) {
        if (format == null || format.isBlank()) {
            throw new IllegalArgumentException("Format must not be null or empty.");
        }

        switch (format.trim().toLowerCase()) {
            case "csv":
                return new CSVExporter();
            case "json":
                return new JSONExporter();
            default:
                throw new IllegalArgumentException("Unsupported export format: " + format);
        }
    }
}
