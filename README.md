# Library Management System

A console-based library management application built in Java, focused on efficient data structure design for catalog lookups and priority-based reservation handling.

## Features

- **Book catalog management** — add, search, and update books with O(1) average-case lookup using custom `HashMap` configurations
- **Priority-based reservations** — automated waiting list implemented with a Max-Heap (`PriorityQueue`) that ranks reservations by membership tier first, then by request timestamp
- **Issue / return workflow** — tracks book availability, due dates, and return status
- **Edge case handling** — gracefully handles inventory exhaustion (no copies available), invalid returns (returning a book not issued to the member), and duplicate reservation attempts
- **Membership tiers** — supports differentiated reservation priority for Standard / Premium members

## Tech Stack

- Java 17
- Java Collections Framework (`HashMap`, `PriorityQueue`, `Comparator`)
- Object-Oriented Design (encapsulation, inheritance for member/book hierarchies)

## Project Structure

```
library-management-system/
├── src/
│   ├── Main.java
│   ├── models/
│   │   ├── Book.java
│   │   ├── Member.java
│   │   └── Reservation.java
│   ├── services/
│   │   ├── CatalogService.java
│   │   ├── ReservationService.java
│   │   └── IssueService.java
│   └── exceptions/
│       ├── InventoryExhaustedException.java
│       └── InvalidReturnException.java
└── README.md
```

## Design Notes

### Catalog lookups — O(1)
Books are indexed by ISBN in a custom-configured `HashMap`, avoiding linear scans across the catalog even as inventory scales.

### Reservation waiting list — Max-Heap
When a book has zero available copies, reservation requests are pushed onto a `PriorityQueue` ordered by:
1. Membership tier (Premium > Standard)
2. Request timestamp (earlier requests win ties)

This ensures fair, deterministic ordering without manually re-sorting the list on every new request.

### Edge cases handled
- Attempting to issue a book with zero copies available → queued instead of failing silently
- Returning a book not currently issued to that member → rejected with a clear error, not a silent no-op
- Duplicate reservation by the same member → blocked

## Getting Started

### Prerequisites
- JDK 17+

### Build & Run

```bash
git clone https://github.com/InnocentPerson/library-management-system.git
cd library-management-system
javac -d bin src/**/*.java
java -cp bin Main
```

## Sample Usage

```
> add-book "Clean Code" "Robert Martin" 3
> issue-book "Clean Code" member123
> issue-book "Clean Code" member456   # no copies left → added to waitlist
> return-book "Clean Code" member123  # member456 auto-notified as next in line
```

## Future Improvements

- [ ] Persist catalog state to a file/database instead of in-memory only
- [ ] Add fine calculation for overdue returns
- [ ] Unit tests for edge-case scenarios

## License

MIT
