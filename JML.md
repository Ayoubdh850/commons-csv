<!-- Licensed to the Apache Software Foundation (ASF) under one or more

contributor license agreements. See the NOTICE file distributed with

this work for additional information regarding copyright ownership.

The ASF licenses this file to You under the Apache License, Version 2.0

(the "License"); you may not use this file except in compliance with

the License. You may obtain a copy of the License at

https://www.apache.org/licenses/LICENSE-2.0



Unless required by applicable law or agreed to in writing, software

distributed under the License is distributed on an "AS IS" BASIS,

WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

See the License for the specific language governing permissions and

limitations under the License. -->



\# JML Formal Specifications



This document describes the formal specifications added to the CSV Analyzer and their verification with OpenJML.



\## Specified Classes



The JML specifications are included in the following application classes:



\- `CsvAnalysis.java`

\- `CsvStats.java`



\## CsvAnalysis



The `CsvAnalysis` class contains pure helper methods for CSV analysis.



\### countEmptyCells(String\[] cells)



\- Requires a non-null array.

\- Requires every array element to be non-null.

\- Ensures the returned count is between zero and the array length.

\- Uses loop invariants and a decreasing expression to specify loop progress.



\### isValidRow(int actualColumns, int expectedColumns)



\- Requires `expectedColumns >= 0`.

\- Ensures the result is equivalent to comparing the actual and expected column counts.

\- Declared as a pure method.



\## CsvStats



The `CsvStats` class maintains counters for valid and invalid rows.



Its specifications include:



\- Class invariants ensuring both counters remain between zero and `MAX\_ROWS`.

\- Constructor postconditions ensuring both counters start at zero.

\- Preconditions and postconditions for recording valid and invalid rows.

\- Assignment constraints specifying which counter each operation may modify.

\- Pure getter methods.

\- Postconditions for `totalRows()` ensuring the returned sum is within the specified bounds.



\## OpenJML Verification



OpenJML is used to statically check the JML specifications.



From the project root, run:



```bash

\~/openjml/openjml --esc \\

webapp/src/main/java/com/example/csv\_analyze/CsvAnalysis.java \\

webapp/src/main/java/com/example/csv\_analyze/CsvStats.java

```



A successful verification should complete without JML verification errors.



\## JML Demonstration



An additional demonstration source file is available at:



`webapp/jml/com/example/csv\_analyze/JmlDemo.java`



It can be used to demonstrate the specified helper methods and their behavior.



\*Verification status should be confirmed by running OpenJML in the target environment.\*

