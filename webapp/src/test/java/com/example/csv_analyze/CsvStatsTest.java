package com.example.csv_analyze;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CsvStatsTest {

    @Test
    void newStatsAreZero() {
        CsvStats stats = new CsvStats();
        assertEquals(0, stats.getValidRows());
        assertEquals(0, stats.getInvalidRows());
        assertEquals(0, stats.totalRows());
    }

    @Test
    void recordsValidRows() {
        CsvStats stats = new CsvStats();
        stats.recordValidRow();
        stats.recordValidRow();
        assertEquals(2, stats.getValidRows());
        assertEquals(0, stats.getInvalidRows());
    }

    @Test
    void recordsInvalidRows() {
        CsvStats stats = new CsvStats();
        stats.recordInvalidRow();
        assertEquals(0, stats.getValidRows());
        assertEquals(1, stats.getInvalidRows());
    }

    @Test
    void totalIsSumOfBothCounters() {
        CsvStats stats = new CsvStats();
        stats.recordValidRow();
        stats.recordValidRow();
        stats.recordInvalidRow();
        assertEquals(3, stats.totalRows());
    }
}
