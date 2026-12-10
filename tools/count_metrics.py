#!/usr/bin/env python3
"""Counts the same metrics for the original and the maintained version.
Run from the project folder:  python3 tools/count_metrics.py
Counting rules (the same for both versions, Java files in src/main/java only):
  files   = number of .java files (each file has one class/interface/enum)
  LOC     = physical lines / non-blank lines / code lines (no blank, no comment lines)
  methods = methods + constructors + interface method declarations
"""
import re, sys, pathlib

root = pathlib.Path(sys.argv[1] if len(sys.argv) > 1 else "src/main/java")
KEYWORDS = {"if", "for", "while", "switch", "catch", "return", "new", "throw", "else", "synchronized"}

def strip(code):
    code = re.sub(r"/\*.*?\*/", "", code, flags=re.S)
    code = re.sub(r"//[^\n]*", "", code)
    code = re.sub(r'"(?:\\.|[^"\\])*"', '""', code)
    return re.sub(r"@\w+\([^()]*\)", "", code)     # remove annotations that have arguments

DECL = re.compile(
    r"(?:^|(?<=[;{}]))\s*(?:@\w+\s*)*"
    r"(?:(?:public|protected|private|static|final|abstract|default|synchronized)\s+)*"
    r"(?:<[^>]+>\s*)?(?:([\w.<>\[\],? ]+?)\s+)?(\w+)\s*\(([^()]*)\)\s*(?:throws[^{;]*)?([{;])")

files = sorted(root.rglob("*.java"))
phys = nonblank = codeonly = methods = 0
for f in files:
    text = f.read_text(encoding="utf-8")
    lines = text.splitlines()
    phys += len(lines)
    nonblank += sum(1 for l in lines if l.strip())
    codeonly += sum(1 for l in lines if l.strip() and not l.strip().startswith(("//", "/*", "*")))
    clean = strip(text)
    is_interface = re.search(r"\binterface\s+" + f.stem, clean) is not None
    for m in DECL.finditer(clean):
        rtype, name, _, end = m.groups()
        if name in KEYWORDS or (rtype and rtype.split()[-1] in KEYWORDS):
            continue
        if rtype is None:                       # constructor
            if name == f.stem and end == "{":
                methods += 1
        elif end == "{" or (end == ";" and is_interface):
            methods += 1
print(f"Java files (classes/interfaces/enums): {len(files)}")
print(f"LOC physical lines: {phys}")
print(f"LOC non-blank lines: {nonblank}")
print(f"LOC code lines (no blank, no comments): {codeonly}")
print(f"Methods + constructors: {methods}")
