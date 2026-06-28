# Git / GitHub Setup

These steps assume you have Git and the GitHub CLI (`gh`) installed, and that your GitHub account is already authenticated on this machine.

From the repository root (`c:\Users\workingUser\abstract-factory-demo`):

1) Initialize a new repository and make the initial commit

```powershell
git init
git add .
git commit -m "Initial commit: Abstract Factory demo"
```

2) Create a repository on GitHub and add the remote

Option A — using `gh` (recommended):

```powershell
# create a new repo under your GitHub account (replace description if desired)
gh repo create abstract-factory-demo --public --source=. --remote=origin --push
```

This command creates the remote repo and pushes your local commit.

Option B — using Git manually (if you already created the repo on github.com):

```powershell
# replace URL with your GitHub repo URL
git remote add origin https://github.com/<your-username>/abstract-factory-demo.git
git branch -M main
git push -u origin main
```

3) Verify remote

```powershell
git remote -v
```

Troubleshooting

- If `gh` is not installed, install it from https://cli.github.com
- If authentication fails, run `gh auth login` to sign in interactively

That's it — your project will be on GitHub and linked to `origin`.
