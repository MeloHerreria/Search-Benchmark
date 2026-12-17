Search Algorithms: Linear Search and Binary Search

Authors: Anthony Quinatoa, Andy López, Melanie Herreira
Programming Language: Java
Development Environment: IntelliJ IDEA
Input Size: 1,000,000 Records
Project Type: Academic Programming Project

1. Project Overview

This project focuses on the implementation and comparison of two fundamental search algorithms: Linear Search and Binary Search, using the Java programming language and Object-Oriented Programming (OOP) principles.

The project uses a dataset containing 1,000,000 records to analyze the performance, computational complexity, and preparation cost of each algorithm.

The main purpose is to understand how these algorithms operate, identify their differences, and evaluate their efficiency when searching for specific elements within a large dataset.

2. Project Objectives

The main objectives of this project are:

Implement Linear Search and Binary Search using Java.
Understand the operating principles of each algorithm.
Compare their computational complexity.
Identify the conditions required for each search method.
Analyze the cost of preparing data before performing a search.
Evaluate their performance using a dataset of 1,000,000 records.
3. Technologies and Tools

The following technologies and tools were used in the development of this project:

Technology	Purpose
Java	Main programming language
IntelliJ IDEA	Integrated development environment
Object-Oriented Programming	Application structure and organization
Git	Version control
GitHub	Source code repository
4. Project Structure

The project is organized into three Java classes, each with a specific responsibility.

text
SearchProject/
│
├── src/
│   ├── LinearSearch.java
│   ├── BinarySearch.java
│   └── Main.java
│
└── README.md

4.1 LinearSearch.java

This class implements the Linear Search algorithm.

It searches for a target value by examining each element of the array sequentially, starting from the first position.

The algorithm stops when the target is found or when all elements have been checked.

Main characteristics:

Works with sorted and unsorted arrays.
Does not require prior data organization.
Checks elements sequentially.
Returns the index of the element if it is found.
Returns -1 if the element does not exist.

Time Complexity:

Best Case: O(1)
Average Case: O(n)
Worst Case: O(n)
4.2 BinarySearch.java

This class implements the Binary Search algorithm.

It searches for a target value by repeatedly dividing the search interval into two halves.

At each iteration, the algorithm compares the target with the middle element and determines which half should be examined next.

Main characteristics:

Requires the array to be sorted before searching.
Uses left and right boundaries to define the search interval.
Reduces the search space by approximately half in each iteration.
Returns the index of the element if it is found.
Returns -1 if the element does not exist.

Time Complexity:

Best Case: O(1)
Average Case: O(log n)
Worst Case: O(log n)
4.3 Main.java

This class contains the main method and controls the execution of the application.

Its main responsibilities are:

Create the original array containing the input records.
Display the original array.
Request a target value from the user.
Execute the Linear Search algorithm.
Create a copy of the original array.
Sort the copied array before executing Binary Search.
Execute the Binary Search algorithm.
Display the search results and algorithm characteristics.

The original array remains unchanged during the sorting process because a copy is used for Binary Search.

5. Algorithm Comparison

The following table summarizes the main differences between both algorithms.

Feature	Linear Search	Binary Search
Search method	Sequential	Divide and conquer
Input size	1,000,000	1,000,000
Requires sorted data	No	Yes
Best-case complexity	O(1)	O(1)
Average-case complexity	O(n)	O(log n)
Worst-case complexity	O(n)	O(log n)
Preparation cost	None	Sorting if necessary
6. Input Size and Computational Analysis

The project considers a dataset containing 1,000,000 records.

The size of the input is important because the number of operations required by an algorithm can increase as the dataset grows.

For one million distinct elements:

Linear Search

In the worst case, Linear Search may need to examine all 1,000,000 elements before finding the target or determining that it does not exist.

Binary Search

Binary Search significantly reduces the search space by dividing it into two halves in each iteration.

For one million elements, it requires at most 20 comparisons in the worst case.

These values represent theoretical comparison counts and do not represent actual execution times.

7. Data Preparation Cost

An important difference between the algorithms is the preparation required before searching.

Linear Search:

Linear Search can operate directly on an unsorted array. Therefore, it does not require an additional sorting operation.

Binary Search:

Binary Search requires an ordered array. If the original data is unsorted, it must first be sorted.

The sorting operation has a typical time complexity of O(n log n), depending on the sorting algorithm used.

However, when multiple searches are performed on the same dataset, the sorting cost can be distributed across those searches because the array can be sorted once and reused.

8. Application Scenarios

The following scenarios illustrate when each algorithm is more appropriate.

Scenario	Recommended Algorithm	Explanation
Unsorted data	Linear Search	No sorting is necessary.
Already sorted data	Binary Search	Takes advantage of the existing order.
Only one search	Linear Search	Avoids the initial sorting cost.
Thousands of searches	Binary Search	Reduces the number of comparisons per search.
Frequently changing data	Linear Search	Avoids repeatedly sorting the dataset.
Almost static data	Binary Search	The dataset can be sorted once and searched multiple times.
9. How to Run the Project

To execute the application using IntelliJ IDEA, follow these instructions:

Open IntelliJ IDEA.
Create a new Java project or open the existing project.
Configure a compatible Java Development Kit (JDK).
Create the three classes inside the source directory:
LinearSearch.java
BinarySearch.java
Main.java
Copy the corresponding source code into each class.
Open the Main.java file.
Run the application.
Enter the number you want to search for.
Review the results displayed in the console.
10. Expected Program Output

When the program is executed, the console displays:

The original array.
The target number entered by the user.
The results of Linear Search.
The sorted array used by Binary Search.
The results of Binary Search.
The position of the target element, if found.
The time complexity of each algorithm.
The preparation cost associated with each search method.

If execution-time measurements are included, their values may vary depending on the computer's hardware, operating system, Java version, and system workload.

11. Conclusion

This project demonstrates the implementation and comparison of Linear Search and Binary Search using Java and Object-Oriented Programming principles.

The analysis shows that Linear Search is a practical option when working with unsorted datasets or when performing occasional searches, since it does not require prior sorting.

In contrast, Binary Search is significantly more efficient for large, sorted datasets because it reduces the search space by half in each iteration.

Using an input size of 1,000,000 records makes the differences in computational complexity easier to understand and demonstrates why selecting an appropriate search algorithm is essential when developing efficient software applications.

The project also highlights the importance of considering data preparation costs, especially when deciding whether sorting a dataset is beneficial for future searches.

12. Authors

This project was developed collaboratively by:

Anthony Quinatoa
Andy López
Melanie Herreira
