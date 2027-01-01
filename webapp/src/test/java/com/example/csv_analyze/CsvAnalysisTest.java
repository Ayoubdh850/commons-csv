package com.example.csv_analyze;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CsvAnalysisTest {

    @Test
    void countsNoEmptyCellsInFullRecord() {
        assertEquals(0, CsvAnalysis.countEmptyCells(new String[] {"a", "b", "c"}));
    }

    @Test
    void countsEmptyCells() {
        assertEquals(2, CsvAnalysis.countEmptyCells(new String[] {"a", "", "c", ""}));
    }

    @Test
    void countsAllCellsWhenAllEmpty() {
        assertEquals(3, CsvAnalysis.countEmptyCells(new String[] {"", "", ""}));
    }

    @Test
    void emptyRecordHasNoEmptyCells() {
        assertEquals(0, CsvAnalysis.countEmptyCells(new String[0]));
    }

    @Test
    void blankCellIsNotEmpty() {
        assertEquals(0, CsvAnalysis.countEmptyCells(new String[] {" "}));
    }

    @Test
    void rowWithSameColumnCountIsValid() {
        assertTrue(CsvAnalysis.isValidRow(3, 3));
    }

    @Test
    void rowWithFewerColumnsIsInvalid() {
        assertFalse(CsvAnalysis.isValidRow(2, 3));
    }

    @Test
    void rowWithMoreColumnsIsInvalid() {
        assertFalse(CsvAnalysis.isValidRow(4, 3));
    }
}
