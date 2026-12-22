# Expected Results – Student Marks Management System

## 1. Program Overview
The Student Marks Management System is a Java console-based application.
It accepts student details, validates marks, calculates total marks,
percentage and grade, displays a report table, identifies the class topper,
and searches for students using their roll number.

## 2. Expected Input

- Number of students
- Student name
- Roll number
- Marks in 5 subjects (0–100)

## 3. Expected Output

### Test Case 1: Valid Student Details

**Input:**
```text
Enter number of students: 2

Enter details of Student 1
Enter name: Poojitha
Enter roll number: 101
Enter subject 1 marks: 95
Enter subject 2 marks: 90
Enter subject 3 marks: 85
Enter subject 4 marks: 92
Enter subject 5 marks: 88

Enter details of Student 2
Enter name: Kavya
Enter roll number: 102
Enter subject 1 marks: 75
Enter subject 2 marks: 80
Enter subject 3 marks: 70
Enter subject 4 marks: 85
Enter subject 5 marks: 90
```

**Expected Output:**
```text
--------------- STUDENT REPORT ---------------

Name            Roll No    Total      Percentage   Grade
Poojitha        101        450        90.00         A
Kavya           102        400        80.00         B

Class Topper: Poojitha
Roll Number: 101
Total Marks: 450
```

### Test Case 2: Invalid Marks Validation

**Input:**
```text
Enter subject 1 marks: 120
```

**Expected Output:**
```text
Invalid marks! Enter between 0 and 100.
```

The program should ask the user to enter the marks again.

### Test Case 3: Grade Calculation

| Percentage | Expected Grade |
|---|---|
| 95 | A |
| 80 | B |
| 65 | C |
| 45 | D |
| 30 | F |

### Test Case 4: Student Search – Student Found

**Input:**
```text
Enter roll number to search: 101
```

**Expected Output:**
```text
Student Found!
Name: Poojitha
Roll Number: 101
Total: 450
Percentage: 90.0
Grade: A
```

### Test Case 5: Student Search – Student Not Found

**Input:**
```text
Enter roll number to search: 105
```

**Expected Output:**
```text
Student not found!
```

## 4. Expected Functional Results

1. The program should accept multiple student details.
2. It should store marks for five subjects.
3. It should reject marks below 0 or above 100.
4. It should calculate total marks correctly.
5. It should calculate percentage correctly.
6. It should assign grades based on percentage.
7. It should display a formatted student report.
8. It should identify the class topper.
9. It should search for a student using roll number.

## 5. Conclusion

The Student Marks Management System should execute successfully
and produce accurate results for student details, marks validation,
total, percentage, grade calculation, class topper identification,
and student searching.
