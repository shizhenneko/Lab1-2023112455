$ErrorActionPreference = "Stop"
$PSNativeCommandUseErrorActionPreference = $false

$root = "C:\Users\86159\Desktop\Lab1-2023112455"
$demo = Join-Path $root "out\git-lab-demo"
$logs = Join-Path $root "out\git-evidence\logs"
$studentBranch = "2023112455"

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

function Set-ContentUtf8NoBom {
    param(
        [string]$Path,
        [string]$Value
    )
    $utf8NoBom = New-Object System.Text.UTF8Encoding($false)
    [System.IO.File]::WriteAllText($Path, $Value, $utf8NoBom)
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
    Set-ContentUtf8NoBom -Path $Path -Value $content.Replace($OldValue, $NewValue)
}

function Resolve-C4IntoB1 {
    $readme = @"
# Lab1 Java Project - B1 and C4 merged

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
        // The second Git scenario keeps the normalization flow explicit.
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

    Set-ContentUtf8NoBom -Path (Join-Path $demo "README.md") -Value $readme
    Set-ContentUtf8NoBom -Path (Join-Path $demo "src\main\java\lab1\util\TextNormalizer.java") -Value $normalizer
    git add README.md src/main/java/lab1/util/TextNormalizer.java
    git commit -m "Merge C4 into B1 with manual conflict resolution"
}

function Resolve-B2IntoStudentBranch {
    $readme = @"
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
        // The second Git scenario keeps the normalization flow explicit.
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

    Set-ContentUtf8NoBom -Path (Join-Path $demo "README.md") -Value $readme
    Set-ContentUtf8NoBom -Path (Join-Path $demo "src\main\java\lab1\util\TextNormalizer.java") -Value $normalizer
    git add README.md src/main/java/lab1/util/TextNormalizer.java
    git commit -m "Merge B2 into 2023112455 with manual resolution"
}

Push-Location $demo
try {
    Write-StepLog "12_r1_branch_list_and_checkout_master" {
        "git branch -a"
        git branch -a
        ""
        "git checkout master"
        cmd /c "git checkout master 2>&1"
    }

    cmd /c "git checkout -b B1 2>&1" | Out-Null
    cmd /c "git checkout master 2>&1" | Out-Null
    cmd /c "git checkout -b B2 2>&1" | Out-Null
    Write-StepLog "13_r2_create_b1_b2" {
        "git branch -a"
        git branch -a
    }

    cmd /c "git checkout -b C4 2>&1" | Out-Null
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

    cmd /c "git checkout B1 2>&1" | Out-Null
    Replace-InFile (Join-Path $demo "README.md") "# Lab1 Java Project" "# Lab1 Java Project - B1 branch"
    Replace-InFile (Join-Path $demo "src\main\java\lab1\util\TextNormalizer.java") "        return words;" "        // B1 branch records a different note for the merge exercise.`r`n        return words;"
    git add README.md src/main/java/lab1/util/TextNormalizer.java
    Write-StepLog "16_r5_commit_on_b1" {
        "git commit -m ""B1 updates README and TextNormalizer"""
        git commit -m "B1 updates README and TextNormalizer"
    }

    Write-StepLog "17_r6_merge_c4_into_b1" {
        "git merge C4"
        $mergeOutput = git merge C4 2>&1
        $mergeOutput
        if ($LASTEXITCODE -ne 0) {
            Resolve-C4IntoB1
        }
        ""
        "git status --short"
        git status --short
        ""
        "git log --oneline --decorate -5"
        git log --oneline --decorate -5
    }

    cmd /c "git checkout B2 2>&1" | Out-Null
    Replace-InFile (Join-Path $demo "README.md") "# Lab1 Java Project" "# Lab1 Java Project - B2 branch"
    Replace-InFile (Join-Path $demo "src\main\java\lab1\util\TextNormalizer.java") "        return words;" "        // B2 branch keeps its own note before the final student merge.`r`n        return words;"
    git add README.md src/main/java/lab1/util/TextNormalizer.java
    Write-StepLog "18_r7_commit_on_b2" {
        "git commit -m ""B2 updates README and TextNormalizer"""
        git commit -m "B2 updates README and TextNormalizer"
    }

    cmd /c "git checkout B1 2>&1" | Out-Null
    Write-StepLog "19_r8_branch_merge_status" {
        "git branch --merged"
        git branch --merged
        ""
        "git branch --no-merged"
        git branch --no-merged
    }

    git branch -d C4 | Out-Null
    cmd /c "git checkout -b $studentBranch 2>&1" | Out-Null
    Write-StepLog "20_r9_merge_unmerged_into_student_branch" {
        "git merge B2"
        $mergeOutput = git merge B2 2>&1
        $mergeOutput
        if ($LASTEXITCODE -ne 0) {
            Resolve-B2IntoStudentBranch
        }
        ""
        "git branch -a"
        git branch -a
    }

    Write-StepLog "21_r10_push_student_branch" {
        "git push -u origin $studentBranch"
        cmd /c "git push -u origin $studentBranch 2>&1"
    }

    Write-StepLog "22_r11_version_tree" {
        "git log --graph --oneline --decorate --all"
        git log --graph --oneline --decorate --all
    }
}
finally {
    Pop-Location
}
