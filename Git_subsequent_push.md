## Git commands for subsequent push after first time

```bash
git add .

git commit -m "commit message"

git push
```

## Explained 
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