package com.example.csv_analyze.bench;

import java.io.IOException;
import java.io.StringReader;
import java.util.concurrent.TimeUnit;
import com.example.csv_analyze.CsvAnalysis;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;
import org.openjdk.jmh.infra.Blackhole;

/**
 * Measures the most demanding part of the CSV Analyzer: parsing an uploaded file
 * and analysing every record (invalid rows, empty cells).
 */
@State(Scope.Benchmark)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@Warmup(iterations = 3, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(1)
public class CsvParseBenchmark {

    private static final CSVFormat FORMAT = CSVFormat.DEFAULT.builder()
            .setHeader()
            .setSkipHeaderRecord(true)
            .get();

    @Param({"1000", "10000", "100000"})
    private int rows;

    private String csv;

    @Setup
    public void setUp() {
        StringBuilder sb = new StringBuilder("id,name,email,city\n");
        for (int i = 0; i < rows; i++) {
            sb.append(i).append(",user").append(i)
              .append(",user").append(i).append("@example.com,");
            if (i % 10 != 0) {
                sb.append("Salerno");
            }
            sb.append('\n');
        }
        csv = sb.toString();
    }

    /** Baseline: only parse the records. */
    @Benchmark
    public void parseOnly(final Blackhole bh) throws IOException {
        try (CSVParser parser = FORMAT.parse(new StringReader(csv))) {
            for (CSVRecord record : parser) {
                bh.consume(record);
            }
        }
    }

    /** Parse and analyse every record using the application's analysis logic. */
    @Benchmark
    public void parseAndAnalyse(final Blackhole bh) throws IOException {
        int emptyCells = 0;
        int invalidRows = 0;

        try (CSVParser parser = FORMAT.parse(new StringReader(csv))) {
            int expected = parser.getHeaderMap().size();

            for (CSVRecord record : parser) {
                bh.consume(record);

                if (!CsvAnalysis.isValidRow(record.size(), expected)) {
                    invalidRows++;
                    continue;
                }

                emptyCells += CsvAnalysis.countEmptyCells(record.values());
            }
        }

        bh.consume(emptyCells);
        bh.consume(invalidRows);
    }
}
