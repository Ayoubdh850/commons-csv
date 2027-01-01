package com.example.csv_analyze;

/**
 * Counters of valid and invalid rows. The class invariants keep every value
 * inside a range where int arithmetic can never overflow.
 */
public final class CsvStats {

    /** Upper bound for each counter. */
    public static final int MAX_ROWS = 1_000_000;

    private /*@ spec_public @*/ int validRows;
    private /*@ spec_public @*/ int invalidRows;

    //@ public invariant 0 <= validRows && validRows <= MAX_ROWS;
    //@ public invariant 0 <= invalidRows && invalidRows <= MAX_ROWS;

    /*@ public normal_behavior
      @   assignable validRows, invalidRows;
      @   ensures validRows == 0 && invalidRows == 0;
      @*/
    public CsvStats() {
        this.validRows = 0;
        this.invalidRows = 0;
    }

    /*@ public normal_behavior
      @   requires validRows < MAX_ROWS;
      @   assignable validRows;
      @   ensures validRows == \old(validRows) + 1;
      @   ensures invalidRows == \old(invalidRows);
      @*/
    public void recordValidRow() {
        validRows++;
    }

    /*@ public normal_behavior
      @   requires invalidRows < MAX_ROWS;
      @   assignable invalidRows;
      @   ensures invalidRows == \old(invalidRows) + 1;
      @   ensures validRows == \old(validRows);
      @*/
    public void recordInvalidRow() {
        invalidRows++;
    }

    /*@ public normal_behavior
      @   ensures \result == validRows;
      @*/
    public /*@ pure @*/ int getValidRows() {
        return validRows;
    }

    /*@ public normal_behavior
      @   ensures \result == invalidRows;
      @*/
    public /*@ pure @*/ int getInvalidRows() {
        return invalidRows;
    }

    /*@ public normal_behavior
      @   ensures \result == validRows + invalidRows;
      @   ensures 0 <= \result && \result <= 2 * MAX_ROWS;
      @*/
    public /*@ pure @*/ int totalRows() {
        return validRows + invalidRows;
    }
}
