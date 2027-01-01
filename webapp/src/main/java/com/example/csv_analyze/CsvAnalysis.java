package com.example.csv_analyze;

/**
 * Pure helper logic for CSV analysis, specified with JML and checked with OpenJML.
 */
public final class CsvAnalysis {

    private CsvAnalysis() {
    }

    /**
     * Counts the empty cells of one CSV record.
     *
     * @param cells the cells of the record
     * @return the number of cells whose length is zero
     */
    /*@ public normal_behavior
      @   requires cells != null;
      @   requires (\forall int i; 0 <= i && i < cells.length; cells[i] != null);
      @   ensures 0 <= \result && \result <= cells.length;
      @*/
    public static /*@ pure @*/ int countEmptyCells(final String[] cells) {
        int count = 0;
        //@ maintaining 0 <= i && i <= cells.length;
        //@ maintaining 0 <= count && count <= i;
        //@ decreases cells.length - i;
        for (int i = 0; i < cells.length; i++) {
            if (cells[i].length() == 0) {
                count++;
            }
        }
        return count;
    }

    /**
     * Tells whether a record has the same number of columns as the header.
     *
     * @param actualColumns   the number of cells in the record
     * @param expectedColumns the number of columns in the header
     * @return true when both numbers are equal
     */
    /*@ public normal_behavior
      @   requires expectedColumns >= 0;
      @   ensures \result == (actualColumns == expectedColumns);
      @*/
    public static /*@ pure @*/ boolean isValidRow(final int actualColumns,
                                                  final int expectedColumns) {
        return actualColumns == expectedColumns;
    }
}
