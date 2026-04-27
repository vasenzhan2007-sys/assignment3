# Assignment 3: Sorting and Searching Algorithm Analysis System

**Student:** Yerkezhan Vassenzhan  
**Group:** IT-2504

## Objective
The purpose of this assignment was to implement and compare different sorting and searching algorithms in Java, analyze their performance using execution time, and understand how algorithm efficiency changes with input size and data structure.

# Part 1. Algorithm Implementation

## Task 1. Basic Sorting Algorithm (Bubble Sort)
**Description:**  
Implemented Bubble Sort algorithm which:
- Compares adjacent elements
- Swaps them if they are in the wrong order
- Repeats until the array is sorted

**Time Complexity:**
- Worst case: O(n²)
- Best case: O(n)

**Screen:**  
![Task 1](screens/task1.png)

## Task 2. Advanced Sorting Algorithm (Merge Sort)
**Description:**  
Implemented Merge Sort algorithm which:
- Divides the array into smaller subarrays
- Sorts them recursively
- Merges sorted parts back together

**Time Complexity:**
- O(n log n) in all cases

**Screen:**  
![Task 2](screens/task2.png)

## Task 3. Searching Algorithm (Linear Search)
**Description:**  
Implemented Linear Search which:
- Checks elements one by one
- Returns index of the target if found

**Time Complexity:**
- O(n)

**Screen:**  
![Task 3](screens/task3.png)

# Part 2. Performance Experiments

## Task 4. Execution Time Measurement
**Description:**  
Used `System.nanoTime()` to measure execution time of:
- Bubble Sort
- Merge Sort
- Linear Search

Tested on arrays of different sizes:
- Small (10 elements)
- Medium (100 elements)
- Large (1000 elements)

**Screen:**  
![Task 4-1](screens/task4.png)

## Task 5. Data Types Comparison
**Description:**  
Tested algorithms on:
- Random arrays
- Already sorted arrays

Compared how input type affects performance.

**Screen:**  
![Task 5](screens/task5.png)

# Part 3. Analysis

## Performance Comparison
- Merge Sort performed faster than Bubble Sort for large arrays
- Bubble Sort became significantly slower as input size increased
- Linear Search time increased linearly with array size

## Observations
- Sorted arrays slightly improved Bubble Sort performance
- Merge Sort performance remained stable regardless of input
- Results matched expected Big-O complexity

# Part 4. Screenshots

## Small Array
![Small](screens/small.png)

## Medium Array
![Medium](screens/medium.png)

## Large Array
![Large](screens/large.png)