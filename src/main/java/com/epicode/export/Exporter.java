package com.epicode.export;

import com.epicode.model.Expense;

import java.io.IOException;
import java.util.List;

public interface Exporter {

    /**
     * Exports a list of expenses to a specified file path.
     *
     * @param expenses The list of expenses to export.
     * @param path     The output file path.
     * @throws IOException If the export fails (e.g. write error, invalid path).
     */
    void export(List<Expense> expenses, String path) throws IOException;
}
