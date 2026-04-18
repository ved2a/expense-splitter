# 💰 Expense Splitter - Spring Boot REST API
FSD Lab Project | Runs on http://localhost:8080

## Run the App
```bash
mvn spring-boot:run
```

---

## API Endpoints

### People
| Method | URL | Body | Description |
|--------|-----|------|-------------|
| GET | /api/people | — | Get all people |
| POST | /api/people | `{"name":"Alice"}` | Add a person |
| DELETE | /api/people/{name} | — | Remove a person |

### Expenses
| Method | URL | Body | Description |
|--------|-----|------|-------------|
| GET | /api/expenses | — | Get all expenses |
| POST | /api/expenses | see below | Add an expense |
| GET | /api/expenses/total | — | Get total amount |

#### Add Expense Body:
```json
{
  "description": "Dinner",
  "amount": 300,
  "paidBy": "Alice",
  "splitAmong": ["Alice", "Bob", "Charlie"]
}
```

### Settlements
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/settlements | Who pays whom |

### Reset
| Method | URL | Description |
|--------|-----|-------------|
| DELETE | /api/reset | Clear all data |

---

## Quick Test (in browser or Postman)

1. POST `/api/people` → add Alice, Bob, Charlie
2. POST `/api/expenses` → add a dinner expense
3. GET `/api/settlements` → see who owes whom
