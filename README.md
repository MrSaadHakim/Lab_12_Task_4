**Lab 12 Task 4**
---

This program demonstrates how to sort data while preserving duplicate values.

Unlike TreeSet, which removes duplicates, this solution uses an ArrayList to keep all entries and applies sorting using the Collections utility class.

---

**Program flow**

1. The program loads a text file containing employee names, including duplicates.
2. Data is read line by line using BufferedReader.
3. Each employee is stored in an ArrayList.
4. The collection is sorted using `Collections.sort()` in reverse order.
5. The program prints the sorted list from Z to A, preserving duplicates.

---

Author: Saad Hakim  
Student ID: 61551  
Group: 7