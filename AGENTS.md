# Repository Guidelines

## Project Structure & Module Organization
This repository is currently documentation-first. The primary artifact is `Lab1实验手册-2026.pdf` at the repository root. Git behavior is configured in `.gitattributes`, which enables automatic text normalization. There is no `src/`, `tests/`, or asset directory yet, so keep new files minimal and place them at the root unless a clear structure is introduced.

If you add editable source material for the PDF later, prefer a dedicated folder such as `docs/` or `source/` instead of mixing drafts with release files.

## Build, Test, and Development Commands
There is no build system or automated test suite configured in this repository today.

- `git status`: review pending changes before committing.
- `git diff --stat`: confirm the size and scope of a change.
- `git log --oneline`: inspect recent history; current history starts with `Initial commit`.

For document updates, validate changes by opening the PDF locally and checking page order, formatting, and file name consistency.

## Coding Style & Naming Conventions
Use Markdown for contributor-facing text files such as `AGENTS.md` or future `README.md` files. Keep prose concise and instructional. Use sentence case in paragraphs and clear heading hierarchies with `#`, `##`, and `###`.

File naming should stay descriptive and stable. Preserve existing naming for release artifacts, for example `Lab1实验手册-2026.pdf`. Avoid creating duplicate versions like `final`, `final2`, or timestamp-heavy names unless release policy requires them.

## Testing Guidelines
Because the repository currently stores a PDF rather than source code, testing is manual:

- Confirm the PDF opens without errors.
- Verify renamed or replaced files are still tracked correctly by Git.
- Recheck any visible edits after export, especially pagination and encoding.

If executable code is added later, add a matching `tests/` directory and document the test command in this guide.

## Commit & Pull Request Guidelines
Follow short, imperative commit messages similar to the existing history, for example `Add contributor guide` or `Update lab manual`. Keep each commit focused on one change.

Pull requests should include a brief summary, the reason for the update, and screenshots only when a visual change cannot be reviewed from the PDF itself. Link the relevant task or issue when one exists.
