
#!/usr/bin/env bash

git diff --cached > /tmp/changes.diff

ollama run qwen2.5-coder:7b "

You are a senior Java reviewer.

Review this git diff for:

1. bugs

2. missing tests

3. security issues

4. edge cases

Return concise findings only.

$(cat /tmp/changes.diff)

"

