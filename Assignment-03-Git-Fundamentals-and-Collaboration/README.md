# Day 03 — Assignment 3: Git Fundamentals and Collaboration

## 1. Assignment Title
**Assignment 3 — Git Fundamentals and Collaboration**

## 2. Objective
Demonstrate core Git version-control workflows for a Java/Maven student record project: repository initialization, `.gitignore` configuration, feature branching and merging, deliberate merge conflict creation and resolution, and remote push/pull collaboration.

## 3. Original Problem Statement
1. Create a Git repository for a student record application and add a `README` file.
2. Create a feature branch, implement a small feature, commit the changes, and merge the branch.
3. Create a deliberate merge conflict using two branches and document how you resolved it.
4. Prepare a `.gitignore` suitable for a Java/Maven project.
5. Connect to a remote repository and demonstrate push and pull operations.

*Submission:* Submit the repository URL or local repository archive, commit history, and screenshots or terminal output showing the branch and merge workflow.

## 4. Concepts Covered
- **Repository Initialization & Staging:** `git init -b main`, `git add`, `git commit`, `git status --ignored`.
- **Branching & Merging:** `git checkout -b`, `git merge --no-ff` (preserving branch topology).
- **Merge Conflict Resolution:** Recognizing `<<<<<<< HEAD` / `=======` / `>>>>>>>` markers, resolving manually, staging, and committing.
- **Java/Maven `.gitignore`:** Excluding `target/`, `*.class`, `*.jar`, IDE metadata (`.idea/`, `.vscode/`), logs, OS files, and `.env`/secret files.
- **Remote Collaboration:** `git remote add origin`, `git push -u origin main`, `git clone`, `git pull origin main`.

## 5. Technologies Used
- **Git:** Distributed Version Control System
- **Java 21:** `StudentRecordApp.java`
- **PowerShell:** [`demo-git-workflow.ps1`](demo-git-workflow.ps1) reproducible workflow script

## 6. Folder Structure
```text
Day-03-Git-Fundamentals/
├── README.md
├── conflict-resolution-guide.md
├── demo-git-workflow.ps1
├── git-workflow-output.txt
└── student-record-app/
    ├── .gitignore
    ├── README.md
    └── src/main/java/com/hcl/training/day03/
        └── StudentRecordApp.java
```

## 7. Implementation Details
- **[`student-record-app/.gitignore`](student-record-app/.gitignore):** Excludes Maven `target/`, compiled `.class`/`.jar` files, `.idea/`, `.vscode/`, OS files, and `.env`/keystores.
- **[`student-record-app/src/main/java/com/hcl/training/day03/StudentRecordApp.java`](student-record-app/src/main/java/com/hcl/training/day03/StudentRecordApp.java):** Sample Java student record app used across branches.
- **[`demo-git-workflow.ps1`](demo-git-workflow.ps1):** Automates a clean temporary bare remote (`remote-repo.git`), local repo (`student-record-app`), and teammate clone (`teammate-clone`) to execute every Git step end-to-end.
- **[`conflict-resolution-guide.md`](conflict-resolution-guide.md):** Documents the exact conflict markers and resolution steps.

## 8. How to Execute the Project
Run the reproducible Git workflow demo from PowerShell:

```powershell
powershell -ExecutionPolicy Bypass -File Assignment-03-Git-Fundamentals-and-Collaboration\demo-git-workflow.ps1
```

## 9. Sample Input and Output
The full captured terminal output—including `git status --ignored`, feature branch merge, `CONFLICT (content)` markers, conflict resolution commit, `git push`, `git pull`, and `git log --graph --oneline --all --decorate`—is saved in [`git-workflow-output.txt`](git-workflow-output.txt).

## 10. Testing Details
- Verified `.gitignore` ignores `target/app.jar` and `.env` using `git status --ignored`.
- Verified `feature/student-count` merged cleanly into `main`.
- Verified deliberate conflict between `branch-a` and `branch-b` produced conflict markers and resolved cleanly.
- Verified `git push -u origin main` and `git pull origin main` in a separate `teammate-clone` against the bare remote.

## 11. Learning Outcomes
- **Why branch?** Feature branches isolate work in progress so `main` stays deployable.
- **Why `--no-ff`?** Preserves a visible merge commit in history showing when a feature was integrated.
- **Common mistakes:** Committing `target/` or `.env` files (prevented by `.gitignore`), or leaving `<<<<<<<` conflict markers inside Java source files before committing.
