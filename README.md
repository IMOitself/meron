# Meron
track expenses, positively:D

this README.md file is handwritten and not AI generated. just wanted to be clear:D

<details><summary><code>commit messages</code></summary>

- `feat` - add, remove, modify a feature
- `fix` - bugs. be descriptive pls
- `chore` - code refactor, comments, things users wont see
- `repo` - git related, anything viewable only on github
- `docs` - edit README.md, devlogs

sample:
```
feat: add ketchup on my hotdog sandwhich
fix: ketchup bottle has never been refilled yet
chore: rename variable 'ketchup' to 'ketchupBottle'
repo: add github actions for refilling ketchup
readme: add reason why i use ketchup on this sample
```

specific stuff:
- `feat UI` - ui designs (html/css/js)
- `feat FE` - frontend
- `feat BE` - backend

sometimes i forgor to follow these rules. thats why its here in the first place:D

</details>

<details><summary><code>devlogs</code></summary>

## DAY 1 relearn sql commands
- ERD diagram
```mermaid
erDiagram
  transactions {
    string title PK
    string amount
    string more_details
    int category_id FK
  }

  categories {
    string name PK
    string color_hex
    string icon
  }

  transactions }|--|| categories : ""
```

- actual devlog
![](docs/devlog/day1/recording.gif)

- ```
  first time learning mermaid diagrams
  first time learning sqlite
  ```

## DAY 2 call sql commands using java

- run java file
```bash
javac -d classes *.java
java -cp "classes;sqlite-jdbc-3.54.1.0.jar" Main
```

- actual devlog
![](docs/devlog/day2/recording.gif)

- ```
  first time learning sqlite jdbc
  discovered its much better to do apt install default-jdk
  ```

## DAY 3 call sql commands using python
- run python file
```bash
python main.py
```

- actual devlog
![](docs/devlog/day3/recording.gif)

- ```
  first time learning python sqlite3
  ```

## DAY 4 ui design using html/css/js

- **html preview:**
  [ui-design/index.html](https://htmlpreview.github.io/?https://github.com/IMOitself/meron/ui-design/index.html)

</details>