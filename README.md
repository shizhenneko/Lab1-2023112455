# Lab1 Java Project - Final 2023112455 branch

Lab note: second Git modification for scenario R5.

## IntelliJ IDEA
1. Open `C:\Users\86159\Desktop\Lab1-2023112455` as a project root.
2. In `File -> Project Structure -> Project`, set the SDK to your local JDK 23 installation if IDEA does not resolve `openjdk-23` automatically.
3. Wait for IDEA to index the project. `src/main/java` and `src/test/java` are already marked as source roots.
4. Use the bundled run configurations:
   - `Run Main`: starts `lab1.app.TextGraphApplication` with `src/test/resources/sample.txt`
   - `Run Tests`: runs `lab1.tests.TestMain`

## Project Layout
- `src/main/java/lab1/app`: CLI entry point
- `src/main/java/lab1/graph`: graph model and builder
- `src/main/java/lab1/service`: feature services
- `src/main/java/lab1/io`: file loading
- `src/main/java/lab1/util`: text normalization
- `src/test/java/lab1/tests`: unit and integration tests
- `src/test/resources`: sample input files
- `scripts`: PowerShell compile/test scripts

## Git Lab Notes
- This branch preserves the merged B1 and C4 notes.
- B2 changes are also folded into the student-id branch for final delivery.

## Command Line
```powershell
pwsh -NoProfile -File scripts\test.ps1
java -cp out\main lab1.app.TextGraphApplication src\test\resources\sample.txt
```
