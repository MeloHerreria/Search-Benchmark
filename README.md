Search Algorithms Comparison: Linear Search and Binary Search

Programming Language: Java
Development Environment: IntelliJ IDEA
Dataset Size: 1,000,000 Records

1. Project Description

This project focuses on the implementation and comparison of two search algorithms using the Java programming language and Object-Oriented Programming (OOP) principles.

The program works with a dataset containing 1,000,000 records to analyze the performance, time complexity, and preparation cost of each algorithm.

The implemented algorithms are:

Linear Search: Sequentially checks each element in the array until the target value is found or the entire array has been examined.
Binary Search: Divides the search space into two halves in each iteration to locate the target value more efficiently. This algorithm requires the dataset to be sorted beforehand.
2. General Objective

To analyze and compare the efficiency of Linear Search and Binary Search algorithms using a dataset of 1,000,000 records, identifying their characteristics, operating conditions, computational complexity, and performance.

3. Technologies Used
Java
IntelliJ IDEA
Object-Oriented Programming (OOP)
Git
GitHub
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

5. Class Description
5.1 LinearSearch.java

This class implements the Linear Search algorithm. It sequentially traverses the array, comparing each element with the target value until it is found or the entire array has been checked.

Main characteristics:

Does not require sorted data.
Checks elements one by one.
Returns the position of the target element.
Returns -1 if the element is not found.
Time complexity: O(n).
5.2 BinarySearch.java

This class implements the Binary Search algorithm. It searches for an element by repeatedly dividing the sorted array into two halves.

Main characteristics:

Requires the array to be sorted.
Calculates the middle position of the search interval.
Eliminates half of the remaining search space in each iteration.
Returns the position of the target element.
Returns -1 if the element is not found.
Time complexity: O(log n).
5.3 Main.java

This class contains the main method and controls the execution of the program.

Its responsibilities include:

Generating a dataset of 1,000,000 records.
Requesting the target number from the user.
Creating objects of the LinearSearch and BinarySearch classes.
Executing both search algorithms.
Sorting a copy of the original array for Binary Search.
Measuring execution times using System.nanoTime().
Displaying the results in the console.
6. Algorithm Complexity Analysis

The following table presents the computational complexity of both algorithms.

Characteristic	Linear Search	Binary Search
Input size	1,000,000	1,000,000
Requires sorting	No	Yes
Best case	O(1)	O(1)
Average case	O(n)	O(log n)
Worst case	O(n)	O(log n)
Preparation cost	None	O(n log n), if sorting is required

For a dataset containing 1,000,000 distinct elements:

Linear Search can perform up to 1,000,000 comparisons in the worst case.
Binary Search requires at most 20 comparisons in the worst case.

These values represent theoretical comparison counts and do not represent measured execution times.

7. Application Scenarios

The following scenarios identify which algorithm is more appropriate depending on the characteristics of the data.

Scenario	Recommended Algorithm	Reason
Unsorted data	Linear Search	Does not require sorting.
Sorted data	Binary Search	Takes advantage of the sorted structure.
A single search	Linear Search	Avoids the initial sorting cost.
Thousands of searches	Binary Search	Reduces the number of comparisons per search.
Frequently changing data	Linear Search	Avoids repeatedly maintaining sorted order.
Almost static data	Binary Search	The dataset can be sorted once and searched repeatedly.
8. Program Execution

To execute the project using IntelliJ IDEA, follow these steps:

Open IntelliJ IDEA.
Create a new Java project or import the existing project.
Create the three classes: LinearSearch, BinarySearch, and Main.
Copy the corresponding source code into each class.
Verify that the Java Development Kit (JDK) is properly configured.
Open the Main.java file.
Run the program using the Run option.
Enter the number you want to search for.
Observe the results and execution times displayed in the console.
9. Expected Results

After execution, the program displays:

The total number of records.
The target value entered by the user.
The position where the element was found.
The algorithm used for each search.
The time complexity of each algorithm.
The execution time of Linear Search.
The execution time of Binary Search.
The time required to sort the dataset.

The execution times may vary depending on the computer's hardware, operating system, Java version, and system workload.

10. Conclusion

This project demonstrates the differences between Linear Search and Binary Search through the analysis of a dataset containing 1,000,000 records.

Linear Search is a simple and effective method when working with unsorted data or when performing occasional searches. However, its execution time can increase significantly as the dataset grows.

Binary Search provides greater efficiency for large datasets because it reduces the search space by half in each iteration. Nevertheless, it requires the data to be sorted before the search can be performed.

The comparison highlights the importance of algorithmic complexity, data organization, and preparation costs when selecting an appropriate search algorithm.

11. Author Information

Author: Andy López , Anthony Quinatoa , Melanie Herreria

