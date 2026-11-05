# Meron
track expenses, positively:D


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