# PG4200 Algorithms and Data Structures – Exam 2026

Group exam in PG4200 at Kristiania (spring 2026) by Peter Daae and Yrjan Leandro Bastiansen.
Sorting algorithms are implemented and compared on the
[Wine Quality dataset](https://archive.ics.uci.edu/dataset/186/wine+quality) (red and white wines),
sorted by alcohol content.

## Tasks

| Task | File | What it measures |
| --- | --- | --- |
| 1 | `Task1_bubblesort_unoptimised.java`, `Task1_bubblesort_optimised.java` | Time, passes and swaps, with and without early exit |
| 2 | `Task2_insertionsort.java` | Time on the original and a shuffled list |
| 3 | `Task3_mergesort.java` | Number of merge operations |
| 4 | `Task4_quicksort_PivotF/L/R/M.java` | Comparisons with first, last, random and median-of-three pivot |

## Data

P. Cortez, A. Cerdeira, F. Almeida, T. Matos and J. Reis. Modeling wine preferences by data mining
from physicochemical properties. *Decision Support Systems*, 47(4):547-553, 2009.

## Running

Requires JDK 25 and Maven. Open the project in IntelliJ IDEA and run the `main` method of a task
class, or run `main.java` to print the loaded data.
