# FinalProject
# Equipment Rental System

 Members & Section
- Section: 2A
- **Group Members:**
  - CORTES — `Rentable.java`, `RentalApp.java`, `Camera.java`, `PowerTool.java`(menu loop, rental workflow, input validation, summary)

  - EMOTIN — `Equipment.java`(equipment constructors, private field, getters, common wquipment methods)

## Features
- **View Equipment:** Lists all preloaded `Camera` and `PowerTool` items in aligned columns with ID, name, type, daily rate, and availability status (`Available` / `Rented`).
- **Rent Equipment:** Prompts for an equipment ID and number of days, validates ID existence, availability, and day count (`>= 1`), computes the rental fee using each subclass's `calculateFee(days)` method, marks the item `Rented` through a `Rentable` reference, and prints a formatted summary with two decimal places.
- **Error & Input Safety:** Rejects unknown IDs, already-rented items, invalid day counts, and invalid menu choices without changing state, and handles non-numeric input safely without crashing.

## Run Instructions
1. Open all Java source files (`Rentable.java`, `Equipment.java`, `Camera.java`, `PowerTool.java`, and `RentalApp.java`) in the same directory or jGRASP workspace.
2. Compile the program:
   ```bash
   javac Rentable.java Equipment.java Camera.java PowerTool.java RentalApp.java
