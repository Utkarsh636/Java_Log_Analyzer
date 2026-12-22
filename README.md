# Java Log Analyzer

This Java command-line tool counts `INFO`, `WARN`, and `ERROR` entries in an application log and calculates the percentage of errors. It prints valid entries in file order, reports malformed lines by number, and keeps reading.

## Run the sample

You need **JDK 11 or later**. The analyzer uses only the Java standard library.

```sh
git clone https://github.com/Utkarsh636/Java_Log_Analyzer.git
cd Java_Log_Analyzer
mkdir -p out
javac -d out src/*.java
java -cp out LogReader
```

Run the program from the repository root. It reads [`log/application.log`](log/application.log) relative to the working directory.

The sample prints 15 entries followed by this summary.

```text
Total logs = 15
INFO = 7
WARN = 3
ERROR = 5
Error rate = 33.33%
```

To see just the summary on macOS or Linux, run `java -cp out LogReader | tail -n 5`. Warnings still appear on standard error.

## Log format

Each line needs a date, a time, an uppercase level, and a message.

```text
2026-12-21 10:00:04 ERROR Database connection failed
```

| Field | Accepted input |
| --- | --- |
| Timestamp | A valid date and time matching `uuuu-MM-dd HH:mm:ss` |
| Level | `INFO`, `WARN`, or `ERROR` |
| Message | The remaining text, including spaces between words |

Extra spaces or tabs may separate the fields. Blank lines are ignored. Missing fields, invalid dates, and unknown levels produce a warning on standard error.

## How the error rate works

The analyzer divides the number of `ERROR` entries by the number of valid entries and multiplies by 100. A file with one `INFO` entry, one malformed line, and one `ERROR` entry gives **50.00%** because only two entries are valid. With no valid entries, the result is **0.00%**.

## Source guide

| Class | Responsibility |
| --- | --- |
| [`LogReader`](src/LogReader.java) | Reads the file, reports malformed lines, and counts levels with a `HashMap`. |
| [`LogParser`](src/LogParser.java) | Splits each line into four parts, validates the timestamp and level, and creates a log entry. |
| [`LogEntry`](src/LogEntry.java) | Stores the timestamp, level, and message in read-only fields. Its `toString()` formats the entry for printing. |
| [`LogLevel`](src/LogLevel.java) | Defines the three supported severity levels. |

The reader keeps valid entries in an `ArrayList`. It counts levels through `getLevel()` without parsing the text again. Memory use grows with the number and size of valid entries.
