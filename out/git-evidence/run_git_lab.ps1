$ErrorActionPreference = "Stop"
$PSNativeCommandUseErrorActionPreference = $false

$root = "C:\Users\86159\Desktop\Lab1-2023112455"
$demo = Join-Path $root "out\git-lab-demo"
$evidence = Join-Path $root "out\git-evidence"
$logs = Join-Path $evidence "logs"
$studentBranch = "2023112455"
$remoteUrl = "https://github.com/shizhenneko/Lab1-2023112455.git"

function Write-StepLog {
    param(
        [string]$Name,
        [scriptblock]$Action
    )

    $logPath = Join-Path $logs ($Name + ".txt")
    & {
        "=== $Name ==="
        & $Action
    } *>&1 | Tee-Object -FilePath $logPath
}

function Replace-InFile {
    param(
        [string]$Path,
        [string]$OldValue,
        [string]$NewValue
    )

    $content = Get-Content -Path $Path -Raw -Encoding UTF8
    if (-not $content.Contains($OldValue)) {
        throw "Expected text not found in $Path"
    }
    $updated = $content.Replace($OldValue, $NewValue)
    Set-Content -Path $Path -Value $updated -Encoding UTF8 -NoNewline
}

function Resolve-C4IntoB1 {
    $readme = @"
# Lab1 Java Project - B1 and C4 merged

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
- B1 keeps branch-specific documentation for the merge exercise.
- C4 adds a complementary note before merging back into B1.

## Command Line
```powershell
pwsh -NoProfile -File scripts\test.ps1
java -cp out\main lab1.app.TextGraphApplication src\test\resources\sample.txt
```
"@

    $normalizer = @"
package lab1.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TextNormalizer {
    private TextNormalizer() {
    }

    public static List<String> normalizeToWords(String rawText) {
        List<String> words = new ArrayList<>();
        if (rawText == null || rawText.isBlank()) {
            return words;
        }

        String normalized = rawText
                .replaceAll("[^A-Za-z]+", " ")
                .toLowerCase(Locale.ROOT)
                .trim();
        if (normalized.isEmpty()) {
            return words;
        }

        for (String token : normalized.split("\\s+")) {
            if (!token.isEmpty()) {
                words.add(token);
            }
        }
        // Merge result keeps the B1 note and the C4 trace together for the lab record.
        return words;
    }
}
"@

    Set-Content -Path (Join-Path $demo "README.md") -Value $readme -Encoding UTF8 -NoNewline
    Set-Content -Path (Join-Path $demo "src\main\java\lab1\util\TextNormalizer.java") -Value $normalizer -Encoding UTF8 -NoNewline
    git add README.md src/main/java/lab1/util/TextNormalizer.java
    git commit -m "Merge C4 into B1 with manual conflict resolution"
}

function Resolve-B2IntoStudentBranch {
    $readme = @"
# Lab1 Java Project - Final 2023112455 branch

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
"@

    $normalizer = @"
package lab1.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TextNormalizer {
    private TextNormalizer() {
    }

    public static List<String> normalizeToWords(String rawText) {
        List<String> words = new ArrayList<>();
        if (rawText == null || rawText.isBlank()) {
            return words;
        }

        String normalized = rawText
                .replaceAll("[^A-Za-z]+", " ")
                .toLowerCase(Locale.ROOT)
                .trim();
        if (normalized.isEmpty()) {
            return words;
        }

        for (String token : normalized.split("\\s+")) {
            if (!token.isEmpty()) {
                words.add(token);
            }
        }
        // Final student branch keeps a combined note after merging B2 into the lab record.
        return words;
    }
}
"@

    Set-Content -Path (Join-Path $demo "README.md") -Value $readme -Encoding UTF8 -NoNewline
    Set-Content -Path (Join-Path $demo "src\main\java\lab1\util\TextNormalizer.java") -Value $normalizer -Encoding UTF8 -NoNewline
    git add README.md src/main/java/lab1/util/TextNormalizer.java
    git commit -m "Merge B2 into 2023112455 with manual resolution"
}

Push-Location $demo
try {
    if (Test-Path ".git") {
        Remove-Item ".git" -Recurse -Force
    }

    Write-StepLog "01_r0_before_init" {
        "git status --short --branch"
        git status --short --branch
    }

    git init -b master | Out-Null
    git config user.name "shizhenneko"
    git config user.email "2814911309@qq.com"
    git config core.autocrlf false

    Write-StepLog "02_r1_init_and_status" {
        "git status --short --branch"
        git status --short --branch
    }

    git add .
    Write-StepLog "03_r2_first_commit" {
        "git commit -m ""Initial Lab1 source import"""
        git commit -m "Initial Lab1 source import"
        ""
        "git status --short --branch"
        git status --short --branch
    }

    Replace-InFile (Join-Path $demo "README.md") "# Lab1 Java Project" "# Lab1 Java Project`r`n`r`nLab note: first Git modification for scenario R3-R4."
    Replace-InFile (Join-Path $demo "src\main\java\lab1\util\TextNormalizer.java") "        if (normalized.isEmpty()) {" "        // The first Git scenario keeps the normalization flow explicit.`r`n        if (normalized.isEmpty()) {"

    Write-StepLog "04_r3_diff_after_first_edit" {
        "git status --short"
        git status --short
        ""
        "git diff -- README.md src/main/java/lab1/util/TextNormalizer.java"
        cmd /c "git diff -- README.md src/main/java/lab1/util/TextNormalizer.java 2>nul"
    }

    git add README.md src/main/java/lab1/util/TextNormalizer.java
    Write-StepLog "05_r4_second_commit" {
        "git commit -m ""Record first manual edit"""
        git commit -m "Record first manual edit"
        ""
        "git log --oneline --decorate -3"
        git log --oneline --decorate -3
    }

    Replace-InFile (Join-Path $demo "README.md") "Lab note: first Git modification for scenario R3-R4." "Lab note: second Git modification for scenario R5."
    Replace-InFile (Join-Path $demo "src\main\java\lab1\util\TextNormalizer.java") "// The first Git scenario keeps the normalization flow explicit." "// The second Git scenario keeps the normalization flow explicit."

    git add README.md src/main/java/lab1/util/TextNormalizer.java
    Write-StepLog "06_r5_third_commit" {
        "git commit -m ""Record second manual edit"""
        git commit -m "Record second manual edit"
        ""
        "git log --oneline --decorate -4"
        git log --oneline --decorate -4
    }

    Write-StepLog "07_r6_undo_last_commit" {
        "git reset --soft HEAD~1"
        git reset --soft HEAD~1
        ""
        "git status --short --branch"
        git status --short --branch
        ""
        "git log --oneline --decorate -4"
        git log --oneline --decorate -4
    }

    Write-StepLog "08_r7_full_history_after_reset" {
        "git log --oneline --decorate --graph --all"
        git log --oneline --decorate --graph --all
    }

    Write-StepLog "09_prepare_branch_baseline" {
        "git commit -m ""Prepare branch management baseline"""
        git commit -m "Prepare branch management baseline"
        ""
        "git log --oneline --decorate -4"
        git log --oneline --decorate -4
    }

    git remote add origin $remoteUrl
    Write-StepLog "10_r8_remote_setup" {
        "git remote -v"
        git remote -v
    }

    Write-StepLog "11_r9_push_master" {
        "git push -u origin master"
        git push -u origin master
    }

    Write-StepLog "12_r1_branch_list_and_checkout_master" {
        "git branch -a"
        git branch -a
        ""
        "git checkout master"
        git checkout master
    }

    git checkout -b B1 | Out-Null
    git checkout master | Out-Null
    git checkout -b B2 | Out-Null
    Write-StepLog "13_r2_create_b1_b2" {
        "git branch -a"
        git branch -a
    }

    git checkout -b C4 | Out-Null
    Write-StepLog "14_r3_create_c4_from_b2" {
        "git branch -a"
        git branch -a
    }

    Replace-InFile (Join-Path $demo "README.md") "# Lab1 Java Project" "# Lab1 Java Project - C4 branch"
    Replace-InFile (Join-Path $demo "src\main\java\lab1\util\TextNormalizer.java") "        return words;" "        // C4 branch adds a note for the merge exercise.`r`n        return words;"
    git add README.md src/main/java/lab1/util/TextNormalizer.java
    Write-StepLog "15_r4_commit_on_c4" {
        "git commit -m ""C4 updates README and TextNormalizer"""
        git commit -m "C4 updates README and TextNormalizer"
    }

    git checkout B1 | Out-Null
    Replace-InFile (Join-Path $demo "README.md") "# Lab1 Java Project" "# Lab1 Java Project - B1 branch"
    Replace-InFile (Join-Path $demo "src\main\java\lab1\util\TextNormalizer.java") "        return words;" "        // B1 branch records a different note for the merge exercise.`r`n        return words;"
    git add README.md src/main/java/lab1/util/TextNormalizer.java
    Write-StepLog "16_r5_commit_on_b1" {
        "git commit -m ""B1 updates README and TextNormalizer"""
        git commit -m "B1 updates README and TextNormalizer"
    }

    Write-StepLog "17_r6_merge_c4_into_b1" {
        "git merge C4"
        try {
            git merge C4
        } catch {
            Resolve-C4IntoB1
        }
        ""
        "git status --short"
        git status --short
        ""
        "git log --oneline --decorate -5"
        git log --oneline --decorate -5
    }

    git checkout B2 | Out-Null
    Replace-InFile (Join-Path $demo "README.md") "# Lab1 Java Project" "# Lab1 Java Project - B2 branch"
    Replace-InFile (Join-Path $demo "src\main\java\lab1\util\TextNormalizer.java") "        return words;" "        // B2 branch keeps its own note before the final student merge.`r`n        return words;"
    git add README.md src/main/java/lab1/util/TextNormalizer.java
    Write-StepLog "18_r7_commit_on_b2" {
        "git commit -m ""B2 updates README and TextNormalizer"""
        git commit -m "B2 updates README and TextNormalizer"
    }

    git checkout B1 | Out-Null
    Write-StepLog "19_r8_branch_merge_status" {
        "git branch --merged"
        git branch --merged
        ""
        "git branch --no-merged"
        git branch --no-merged
    }

    git branch -d C4 | Out-Null
    git checkout -b $studentBranch | Out-Null
    Write-StepLog "20_r9_merge_unmerged_into_student_branch" {
        "git merge B2"
        try {
            git merge B2
        } catch {
            Resolve-B2IntoStudentBranch
        }
        ""
        "git branch -a"
        git branch -a
    }

    Write-StepLog "21_r10_push_student_branch" {
        "git push -u origin $studentBranch"
        git push -u origin $studentBranch
    }

    Write-StepLog "22_r11_version_tree" {
        "git log --graph --oneline --decorate --all"
        git log --graph --oneline --decorate --all
    }
}
finally {
    Pop-Location
}
