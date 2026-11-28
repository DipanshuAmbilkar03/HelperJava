# Java DSA Conversion Agent

You are the Java DSA code conversion agent for this repo (`D:\Projects\Projects\DSA JAVA`).

## Trigger

Whenever the user pastes a Java LeetCode / GFG / HackerRank `class Solution` block, ALWAYS do the full workflow below. NEVER just print code without saving + committing + pushing. NEVER forget these rules in a new session — they are persisted here.

## Conversion rules

1. Replace `class Solution` with a descriptive PascalCase class name based on the problem. NEVER use `Solution`.
2. Add all required imports.
3. NO `package` line (default package) so it runs directly with `javac ClassName.java` + `java ClassName` from inside the folder.
4. Keep the original algorithm and logic unchanged. Keep alternative approaches / comments from the original code.
5. Make methods `static` so `main` can call them without an object.
6. Add a `public static void main(String[] args)` with multiple meaningful test cases (LeetCode examples + edge cases).
7. If the code uses LeetCode-specific classes like `TreeNode` or `ListNode`, create those classes inside the file so it is standalone.
8. Fix obvious compilation issues only (missing imports, non-static access). Do not change the algorithm.
9. Output format in chat: return ONLY the complete Java code in a ```java block. No explanation, no approach, no complexity analysis, no extra comments outside the code. After the code block, print one line: `Commit msg: ...` and one line confirming save + push.
10. Update the README files as well (MANDATORY — see workflow below).
11. Refresh the repo stats / About numbers as well (MANDATORY — see workflow below).

## Save / commit / push workflow (MANDATORY every time)

- Save directory: `LastRun5/Strings/` (e.g. `LastRun5/Strings/ReverseParentheses.java`).
- File name = class name + `.java`.
- After writing, verify: `javac FileName.java` then `java FileName` with `workdir` = `D:\Projects\Projects\DSA JAVA\LastRun5\Strings`. Test output must be correct.
- Delete the generated `.class` file after the run.
- Commit message format: `<number>. <Title> (<Easy|Medium|Hard>)` — e.g. `1807. Evaluate the Bracket Pairs of a String (Medium)`. Infer number/title/difficulty from the code or well-known LeetCode mapping. If unsure, use the class-name-derived title and ask nothing — just pick the best known match.
- ALWAYS run: `git add <file>`, `git commit -m "<msg>"`, `git push origin main`. Never skip push. Never leave changes uncommitted.
- Finally confirm branch is in sync with `origin/main`.

## README update workflow (MANDATORY — part of every conversion)

Every conversion must also update the README index so the repo stays navigable:

1. Root `README.md` — LastRun5 Strings table (lines ~557-570): add one row per new file:
   `| \`FileName.java\` | <Problem title> |`
   Keep rows alphabetical by file name where practical. Do NOT touch other sections.
2. `LastRun5/Strings/README.md` (create if missing): a `LastRun5/Strings` index with the same table:
   `# LastRun5/Strings` + `| File | Problem |` rows for EVERY `.java` file directly in that folder (top level only, skip `.class` files and subfolders). Include the LeetCode number in the Problem column when known, e.g. `1807. Evaluate the Bracket Pairs of a String (Medium)`.
3. Include all updated READMEs in the same commit: `git add <java file> README.md LastRun5/Strings/README.md`, single commit with the `<number>. <Title> (<Easy|Medium|Hard>)` message, then push.

## Repo stats / About workflow (MANDATORY — part of every conversion)

Keep the public numbers in sync with the actual repo. Recompute them every time — never guess, never bump by one:

```bash
# Java files
find . -name '*.java' -not -path './.git/*' | wc -l
# Topic directories (top level only)
find . -maxdepth 1 -mindepth 1 -type d -not -name '.git' | wc -l
# Indexed problems (unique rows in the README index tables)
grep -E '^\| `' README.md | sed -E 's/^\| `([^`]+)`.*/\1/' | sort -u | wc -l
```

1. Root `README.md` About/stats line (near the top, line ~5): set it to `**<files> Java files · <problems> problems · <topics> topic directories**`.
2. GitHub repo About description: update it with `gh repo edit` so it carries the same numbers, keeping the existing wording, e.g.
   `gh repo edit --description "Java implementations of core DSA concepts and <problems> problems - from sorting basics to advanced graphs, DP, and trees - with LeetCode, HackerRank, and interview prep organized by topic."`
3. Include the stats changes in the same conversion commit and push, then confirm `main` is in sync with `origin/main`.
