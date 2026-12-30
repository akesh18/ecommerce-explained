## Git commands for subsequent push after first time

```bash
git add .

git commit -m "commit message"

git push
```

### Explained 
Pehli baar setup hone ke baad, agli baar jab bhi aap code mein changes karke GitHub par push karna chahein, to sirf yeh **3 commands** chalaani hongi:

1. **Saari modified/new files add karein:**
```bash
git add .
```

2. **Changes ko commit karein (message ke saath):**
```bash
git commit -m "Aapka commit message yahan likhein"
```

3. **GitHub par push karein:**
```bash
git push
```

*(Kyunki pehli baar `-u origin main` use ho chuka hota hai, isliye agli baar sirf `git push` likhna kaafi hota hai.)*

**Tip:** Push karne se pehle agar dekhna chahein ki kaun-kaun si files change hui hain, to `git status` chala kar check kar sakte hain.


### Git commands for first time push 

```bash
git init

git add .

git commit -m "Initial commit"

git branch -M main

git remote add origin https://github.com/username/repo-name.git

git push -u origin main
```

### Explained

Local folder se pehli baar GitHub repository pe code push karne ke commands (GitHub par pehle ek blank repository bana lein):

```bash
# 1. Local folder mein Git initialize karein
git init

# 2. Saari files stage karein
git add .

# 3. Pehla commit banayein
git commit -m "Initial commit"

# 4. Branch ka naam 'main' rakhein
git branch -M main

# 5. GitHub repo ka link add karein
git remote add origin https://github.com/username/repo-name.git

# 6. Code push karein
git push -u origin main
```

**Note:** `username/repo-name.git` ki jagah apni GitHub repository ka actual URL dalein.