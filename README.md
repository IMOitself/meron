# Meron
track expenses, positively:D

<details><summary><code>devlogs<code></summary>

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