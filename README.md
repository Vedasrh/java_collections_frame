# Day 4 - Java Collections

## Tasks Covered
| Task | File | Topic |
|------|------|-------|
| Task 1 | Task1_ListExample.java | ArrayList basics |
| Task 2 | Task2_IterateList.java | Iterate ArrayList (3 methods) |
| Task 3 | Task3_ListOperations.java | add, remove, get, size |
| Task 4 | Task4_SetExample.java | HashSet - unique values |
| Task 5 | Task5_MapExample.java | HashMap - key-value pairs |
| Task 6 | Task6_IterateMap.java | Iterate Map (4 methods) |
| Task 7 | Task7_EmployeeObjects.java | Custom objects in ArrayList |
| Task 8 | Task8_SortList.java | Collections.sort() |
| Task 9 | Task9_RemoveDuplicates.java | Remove duplicates using Set |
| Task 10 | Task10_EmployeeManagement.java | Mini assignment - full CRUD |

## How to Run in VS Code

### Prerequisites
- Install [Java Extension Pack](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack) in VS Code

### Steps
1. Open the `Day4_Collections` folder in VS Code
2. Open any `.java` file from the `src/` folder
3. Click **Run** button (▶) that appears above `main()` method
   — OR —
   Right-click in editor → **Run Java**

### Run from Terminal (if Java is installed)
```bash
# Compile all files
javac -d out src/*.java

# Run a specific task (example)
java -cp out Task1_ListExample
java -cp out Task10_EmployeeManagement
```

## Git Push Commands
```bash
git init
git add .
git commit -m "Day4 Collections"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
git push -u origin main
```
