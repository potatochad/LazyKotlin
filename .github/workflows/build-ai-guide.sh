
#!/bin/bash

set -e

cd "$(dirname "$0")"

python3 - <<'PY'
import os
import subprocess
from pathlib import Path
from urllib.parse import quote

# Get GitHub repository
remote = subprocess.check_output(
    ["git", "remote", "get-url", "origin"],
    text=True
).strip()

remote = remote.removesuffix(".git")

if remote.startswith("git@github.com:"):
    remote = remote.replace("git@github.com:", "https://github.com/")
elif not remote.startswith("https://github.com/"):
    raise Exception("GitHub origin not found")

branch = subprocess.check_output(
    ["git", "branch", "--show-current"],
    text=True
).strip() or "main"

base = f"{remote}/blob/{quote(branch, safe='/')}"

# Folders to ignore
ignored = {
    ".git", ".gradle", ".idea", ".kotlin",
    "build", "__pycache__", ".DS_Store"
}

root = Path(".")
lines = ["# LazyKotlin - AI Repository Guide", ""]

def scan(folder, prefix=""):
    items = sorted(
        [
            p for p in folder.iterdir()
            if p.name not in ignored
            and not p.name.startswith(".DS_")
            and p.name != "InstructionsAI.md"
            and p.name != "build-ai-guide.sh"
        ],
        key=lambda p: (p.is_file(), p.name.lower())
    )

    for i, path in enumerate(items):
        last = i == len(items) - 1
        branch_char = "└── " if last else "├── "
        next_prefix = prefix + ("    " if last else "│   ")

        if path.is_dir():
            lines.append(f"{prefix}{branch_char}{path.name}/")
            scan(path, next_prefix)
        else:
            relative = path.as_posix()
            url = f"{base}/{quote(relative, safe='/')}"
            lines.append(
                f"{prefix}{branch_char}[{path.name}]({url})"
            )

lines.append("```text")
scan(root)
lines.append("```")
lines.append("")
lines.append("Generated automatically by build-ai-guide.sh.")

Path("InstructionsAI.md").write_text(
    "\n".join(lines),
    encoding="utf-8"
)

print("InstructionsAI.md updated successfully.")
print(f"Repository: {remote}")
print(f"Branch: {branch}")
print(f"Files and folders: {len(lines)}")
PY

