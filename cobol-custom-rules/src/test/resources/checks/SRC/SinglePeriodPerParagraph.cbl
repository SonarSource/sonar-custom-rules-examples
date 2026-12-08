       IDENTIFICATION DIVISION.
       PROGRAM-ID. SINGLEPERIOD.
       PROCEDURE DIVISION.
       COMPLIANT-ONE.
           DISPLAY "A"
           DISPLAY "B".
       COMPLIANT-IF.
           IF X = 1
              DISPLAY "C"
           ELSE
              DISPLAY "D"
           END-IF.
       COMPLIANT-EMPTY.
       MULTI-SENTENCE.
           DISPLAY "A".                 *> Noncompliant {{Remove this period: only one period is allowed, at the end of the paragraph.}}
           DISPLAY "B".
       THREE-SENTENCES.
           DISPLAY "A".                 *> Noncompliant
           DISPLAY "B".                 *> Noncompliant
           DISPLAY "C".
       DOUBLE-PERIOD.
           DISPLAY "D"..                *> Noncompliant {{Remove this duplicate period.}}
       LAST-PARA.
           STOP RUN.
