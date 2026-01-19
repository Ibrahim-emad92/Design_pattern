# Decorator Design Pattern – Pizza Shop Example (Java)

A practical demonstration of the **Decorator Design Pattern** using Java.

This example simulates a pizza shop where customers can dynamically add toppings (cheese, olives, mushrooms, etc.) to a base pizza without modifying the original pizza class.

## Why Decorator Pattern?

- Allows adding responsibilities/features to objects **dynamically** and **transparently**.
- Avoids class explosion (creating a new class for every possible pizza combination).
- Respects the **Open/Closed Principle**: open for extension, closed for modification.

## Project Structure
PizzaShop/
├── Pizza.java                  # Component interface
├── PlainPizza.java             # Concrete base pizza
├── PizzaDecorator.java         # Abstract decorator base class
├── CheeseDecorator.java        # Adds extra cheese
├── OlivesDecorator.java        # Adds olives
├── MushroomDecorator.java      # Adds mushrooms
└── PizzaShop.java              # Main class (demo / client)