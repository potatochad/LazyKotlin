#!/bin/bash
set -e

cd "$(git rev-parse --show-toplevel)"

python3 - <<'PY'
import subprocess
from pathlib import Path
from urllib.parse import quote

remote = subprocess.check_output(
    ["git", "remote", "get-url", "origin"],
    text=True
).strip()

if remote.startswith("git@github.com:"):
    remote = remote.replace("git@github.com:", "https://github.com/")
elif remote.startswith("https://github.com/"):
    pass
else:
    raise Exception("GitHub origin not found")

remote = remote.removesuffix(".git")

branch = subprocess.check_output(
    ["git", "branch", "--show-current"],
    text=True
).strip() or "main"

base = f"{remote}/blob/{quote(branch, safe='/')}"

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
            and p.name not in {"InstructionsAI.md", "build-ai-guide.sh"}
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
            lines.append(f"{prefix}{branch_char}[{path.name}]({url})")

lines.append("```text")
scan(root)
lines.append("```")
lines.append("")
lines.append("Generated automatically by build-ai-guide.sh.")

Path("InstructionsAI.md").write_text(
    "\n".join(lines) + "\n",
    encoding="utf-8"
)

print("InstructionsAI.md updated successfully.")
print(f"Repository: {remote}")
print(f"Branch: {branch}")
print(f"Entries: {len(lines)}")
PY

