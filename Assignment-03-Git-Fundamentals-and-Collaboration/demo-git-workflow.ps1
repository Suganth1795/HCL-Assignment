# Reproducible Git Fundamentals & Collaboration Demo (Assignment 3)
$ErrorActionPreference = "Stop"

$workRoot = Join-Path $env:TEMP "day03-git-demo-$(Get-Random)"
$remoteDir = Join-Path $workRoot "remote-repo.git"
$localDir = Join-Path $workRoot "student-record-app"
$teammateDir = Join-Path $workRoot "teammate-clone"

New-Item -ItemType Directory -Path $workRoot -Force | Out-Null

Write-Host "=== 1. Initialize Bare Remote & Local Repository ==="
git init --bare $remoteDir
git init -b main $localDir
Set-Location $localDir
git config user.name "Suganth1795"
git config user.email "suganthcl7@gmail.com"

Copy-Item "C:\PROJECTS\HCL-Assignment\Assignment-03-Git-Fundamentals-and-Collaboration\student-record-app\.gitignore" -Destination $localDir
Copy-Item "C:\PROJECTS\HCL-Assignment\Assignment-03-Git-Fundamentals-and-Collaboration\student-record-app\README.md" -Destination $localDir

New-Item -ItemType Directory -Path "$localDir\src\main\java\com\hcl\training\day03" -Force | Out-Null
@'
package com.hcl.training.day03;

import java.util.List;

public class StudentRecordApp {
    public record Student(int id, String name, double marks) {}

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(101, "Aarav Sharma", 88.5),
                new Student(102, "Priya Nair", 92.0)
        );
        System.out.println("=== Student Record System (v1.0) ===");
        students.forEach(s -> System.out.println(s.id() + " - " + s.name()));
    }
}
'@ | Set-Content "$localDir\src\main\java\com\hcl\training\day03\StudentRecordApp.java"

git add .
git commit -m "chore: initial student record app with README and Java/Maven .gitignore"

Write-Host "`n=== 2. Verify .gitignore Excludes target/ and .env ==="
New-Item -ItemType Directory -Path "$localDir\target" -Force | Out-Null
"dummy" | Set-Content "$localDir\target\app.jar"
"SECRET=12345" | Set-Content "$localDir\.env"
git status --ignored

Write-Host "`n=== 3. Feature Branch & Merge ==="
git checkout -b feature/student-count
Add-Content "$localDir\README.md" "`n## Features`n- Displays total student count."
git add README.md
git commit -m "feat: document student count feature in README"
git checkout main
git merge --no-ff feature/student-count -m "merge: integrate feature/student-count into main"

Write-Host "`n=== 4. Deliberate Merge Conflict & Resolution ==="
git checkout -b branch-a
(Get-Content "$localDir\src\main\java\com\hcl\training\day03\StudentRecordApp.java") -replace 'v1.0', 'v1.1 - Branch A' | Set-Content "$localDir\src\main\java\com\hcl\training\day03\StudentRecordApp.java"
git add src/main/java/com/hcl/training/day03/StudentRecordApp.java
git commit -m "feat(branch-a): update banner to v1.1 - Branch A"

git checkout main
git checkout -b branch-b
(Get-Content "$localDir\src\main\java\com\hcl\training\day03\StudentRecordApp.java") -replace 'v1.0', 'v1.1 - Branch B' | Set-Content "$localDir\src\main\java\com\hcl\training\day03\StudentRecordApp.java"
git add src/main/java/com/hcl/training/day03/StudentRecordApp.java
git commit -m "feat(branch-b): update banner to v1.1 - Branch B"

git checkout main
git merge branch-a -m "merge: integrate branch-a"

Write-Host "--- Attempting merge of branch-b (expecting conflict) ---"
$ErrorActionPreference = "Continue"
git merge branch-b
$ErrorActionPreference = "Stop"

Write-Host "--- Conflict markers detected in StudentRecordApp.java ---"
Get-Content "$localDir\src\main\java\com\hcl\training\day03\StudentRecordApp.java"

Write-Host "--- Resolving conflict manually ---"
@'
package com.hcl.training.day03;

import java.util.List;

public class StudentRecordApp {
    public record Student(int id, String name, double marks) {}

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(101, "Aarav Sharma", 88.5),
                new Student(102, "Priya Nair", 92.0)
        );
        System.out.println("=== Student Record System (v1.2 - Merged & Conflict Resolved) ===");
        students.forEach(s -> System.out.println(s.id() + " - " + s.name()));
    }
}
'@ | Set-Content "$localDir\src\main\java\com\hcl\training\day03\StudentRecordApp.java"

git add src/main/java/com/hcl/training/day03/StudentRecordApp.java
git commit -m "fix(merge): resolve banner conflict between branch-a and branch-b"

Write-Host "`n=== 5. Connect Remote, Push, and Pull ==="
git remote add origin $remoteDir
git push -u origin main

git clone $remoteDir $teammateDir
Set-Location $teammateDir
git config user.name "Teammate"
git config user.email "teammate@example.com"
git pull origin main

Write-Host "`n=== 6. Commit Graph ==="
Set-Location $localDir
git log --graph --oneline --all --decorate

Set-Location C:\PROJECTS\HCL-Assignment
Remove-Item -Path $workRoot -Recurse -Force
