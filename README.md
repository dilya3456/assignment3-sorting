# Assignment 3: Sorting and Searching Algorithm Analysis System

## Overview
This project compares three algorithms:
- **Insertion Sort** (basic sorting)
- **Merge Sort** (advanced sorting)
- **Binary Search** (searching)

The goal was to measure their performance on arrays of different sizes and different input types using `System.nanoTime()`. The program tests small, medium, and large arrays, and compares random and sorted input.

## Algorithm Descriptions

### Insertion Sort
Insertion Sort builds the sorted part of the array step by step by inserting each element into its correct position.

**Time complexity:**
- Best: `O(n)`
- Average: `O(n²)`
- Worst: `O(n²)`

### Merge Sort
Merge Sort divides the array into smaller parts, sorts them recursively, and merges them back together.

**Time complexity:**
- Best: `O(n log n)`
- Average: `O(n log n)`
- Worst: `O(n log n)`

### Binary Search
Binary Search works only on a sorted array. It checks the middle element and cuts the search range in half each step.

**Time complexity:**
- Best: `O(1)`
- Average: `O(log n)`
- Worst: `O(log n)`

## Experimental Results

### Sorting Results

| Size | Input Type | Insertion Sort | Merge Sort |
|------|------------|----------------|------------|
| 10   | Random     | 209 ns         | 431 ns     |
| 10   | Sorted     | 52 ns          | 264 ns     |
| 100  | Random     | 16270 ns       | 2354 ns    |
| 100  | Sorted     | 677 ns         | 2152 ns    |
| 2000 | Random     | 170850 ns      | 71741 ns   |
| 2000 | Sorted     | 1041 ns        | 54974 ns   |

### Searching Results

| Size | Binary Search (Found) | Binary Search (Missing) |
|------|------------------------|-------------------------|
| 10   | 8 ns                   | 3 ns                    |
| 100  | 3 ns                   | 3 ns                    |
| 2000 | 7 ns                   | 8 ns                    |

## Analysis

**Which sorting algorithm performed faster? Why?**  
Insertion Sort was faster on very small arrays and on sorted input. Merge Sort was faster on medium and large random arrays because it scales better.

**How does performance change with input size?**  
As the array size increased, execution time also increased. Insertion Sort became much slower on large random arrays, while Merge Sort remained more stable.

**How does sorted vs unsorted data affect performance?**  
Insertion Sort works much faster on sorted arrays because it makes fewer shifts. Merge Sort is less affected by input order.

**Do the results match Big-O complexity?**  
Yes. The practical results generally match the theoretical complexity.

**Which searching algorithm is more efficient? Why?**  
Binary Search is efficient because it reduces the search interval by half each step.

**Why does Binary Search require a sorted array?**  
Because it must know whether to move left or right after comparing with the middle element.

## Screenshots

### Output for sizes 10 and 100
![Output for sizes 10 and 100](docs/screenshots/output-size-10-100.png)

### Output for size 2000
![Output for size 2000](docs/screenshots/output-size-2000.png)

## Reflection
This assignment helped me understand that algorithm efficiency depends not only on theory but also on input size and input type. I observed that simple algorithms such as Insertion Sort can perform well on small or sorted arrays, while Merge Sort is more effective on larger datasets.

I also learned that Binary Search is very fast, but it only works correctly on sorted arrays. The main challenge was organizing the code into separate classes and making the experiment output clear enough for comparison.