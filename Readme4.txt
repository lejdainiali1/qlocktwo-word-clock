# QLOCKTWO – Deliverable 5: Configuration & Multi-Language Support

## Overview
Deliverable 5 extends the live QLOCKTWO word clock by adding configurable behavior and language abstraction.
The program can now be configured at runtime using command-line arguments without changing the core logic.

The fixed QLOCKTWO letter grid remains unchanged, while the textual time description can be displayed in different languages.

---

## New Features

### 1. Language Selection
The textual time phrase can be displayed in different languages using a language abstraction.

Supported languages:
- English (default)
- German

Language selection is done via command-line arguments.

Examples:
--lang=en
--lang=de

Note:
The QLOCKTWO grid itself remains in English because it represents a fixed physical layout.  
Only the explanatory text line changes language.

---

### 2. 12-Hour / 24-Hour Time Format
The numeric time display can be configured to use either 12-hour or 24-hour format.

Examples:
--24h (default)
--12h

---

### 3. Optional Minute Dots
Minute dots indicate minutes that are not divisible by 5 (0–4 dots).

Configuration:
--dots=on (default)
--dots=off

---

## How It Works (Technical Summary)

1. The program reads command-line arguments using a Config class.
2. A Language interface abstracts the textual time output.
3. The selected language implementation generates the phrase line.
4. The QLOCKTWO grid logic from Deliverables 3 and 4 remains unchanged.
5. The display updates automatically every minute.
6. Configuration changes do not affect the grid mapping or highlighting logic.

This design demonstrates clean separation of concerns and extensibility.

---

## Files Included

- **QlockTwoBasic.java**  
  Main program. Handles configuration, live updating, and printing.

- **Config.java**  
  Parses command-line arguments for language, time format, and dots.

- **Language.java**  
  Interface defining language-specific phrase output.

- **EnglishLanguage.java**  
  English implementation of the Language interface.

- **GermanLanguage.java**  
  German implementation of the Language interface.

- **TimeToWords.java**  
  Core logic for rounding and time-to-words conversion.

- **QlockGrid.java**  
  Fixed QLOCKTWO letter grid.

- **WordMap.java**  
  Maps words to grid positions.

- **TimeToGridWords.java**  
  Converts time into grid tokens.

- **GridHighlighter.java**  
  Highlights and prints the grid and optional minute dots.

---

## How to Run

Examples:
java time.QlockTwoBasic
java time.QlockTwoBasic --lang=de
java time.QlockTwoBasic --lang=en --12h
java time.QlockTwoBasic --lang=de --12h --dots=off

---

## Notes
- The QLOCKTWO grid is intentionally language-independent.
- Only the descriptive phrase line changes language.
- This matches the behavior of a real QLOCKTWO clock with configurable software logic.
- The design allows additional languages to be added easily.
-“All classes are part of the time package; the folder structure in the final submission reflects this package structure.”
---

## Conclusion
Deliverable 5 demonstrates configuration handling, language abstraction, and clean software architecture while preserving the original QLOCKTWO grid logic.