# Quick Sort in Java

Choose a random pivot and partition into smaller, equal, and larger values. Recurse on the smaller side and iterate over the larger side to bound stack depth.

## Big O complexity

For n elements, the implementation uses O(n log n) expected time, O(n²) worst-case time, and O(log n) worst-case auxiliary stack space.

## Run

```sh
javac QuickSort.java
java QuickSort
```

Expected output

```text
[-2, 0, 4, 4, 5]
```
