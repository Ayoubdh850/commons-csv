package com.example.csv_analyze;

/** Small program used to exercise the JML specs with the OpenJML runtime checker (RAC). */
public final class JmlDemo {

    private JmlDemo() {
    }

    public static void main(final String[] args) {
        String[] cells = {"Ali", "", "Tunis", ""};
        System.out.println("empty cells = " + CsvAnalysis.countEmptyCells(cells));
        System.out.println("valid row   = " + CsvAnalysis.isValidRow(4, 4));

        CsvStats stats = new CsvStats();
        stats.recordValidRow();
        stats.recordInvalidRow();
        System.out.println("total rows  = " + stats.totalRows());

        // Precondition violation (null array): RAC reports it, plain Java only throws NPE.
        try {
            CsvAnalysis.countEmptyCells(null);
        } catch (Throwable t) {
            System.out.println("caught: " + t.getClass().getName());
        }
    }
}
