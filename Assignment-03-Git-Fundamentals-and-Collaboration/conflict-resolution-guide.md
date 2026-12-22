# Merge Conflict Resolution Guide (Assignment 3)

## 1. How the Deliberate Conflict Was Created
Two branches (`branch-a` and `branch-b`) were created from the same base commit (`dca60be`) and both modified the **same line** in `StudentRecordApp.java`:

- **`branch-a`:** `System.out.println("=== Student Record System (v1.1 - Branch A) ===");`
- **`branch-b`:** `System.out.println("=== Student Record System (v1.1 - Branch B) ===");`

After merging `branch-a` into `main`, merging `branch-b` into `main` triggered a `CONFLICT (content)` because Git could not automatically decide which version of that line to keep.

## 2. Conflict Markers Observed
```java
<<<<<<< HEAD
        System.out.println("=== Student Record System (v1.1 - Branch A) ===");
=======
        System.out.println("=== Student Record System (v1.1 - Branch B) ===");
>>>>>>> branch-b
```

- `<<<<<<< HEAD` to `=======`: The current `main` branch content (from `branch-a`).
- `=======` to `>>>>>>> branch-b`: The incoming `branch-b` content.

## 3. Resolution Steps
1. Open the conflicted file (`StudentRecordApp.java`) and inspect both changes.
2. Remove the conflict markers (`<<<<<<<`, `=======`, `>>>>>>>`) and combine the intended change into a clean version:
   `System.out.println("=== Student Record System (v1.2 - Merged & Conflict Resolved) ===");`
3. Compile/verify the resolved code so no syntax errors remain.
4. Stage the resolved file: `git add src/main/java/com/hcl/training/day03/StudentRecordApp.java`
5. Commit the merge resolution: `git commit -m "fix(merge): resolve banner conflict between branch-a and branch-b"`
