# SOLID Principles in Kotlin - Notes App Examples

A comprehensive guide demonstrating SOLID principles with practical before/after examples using a Notes App scenario.

## 📚 What are SOLID Principles?

SOLID is an acronym for five object-oriented design principles that make software designs more understandable, flexible, and maintainable.

## 🎯 Project Structure

```
app/src/main/java/com/coding/assignment/github/solidprinciple/
├── model/
│   └── Note.kt                    # Common data model
├── srp/
│   └── SRP.kt                     # Single Responsibility Principle (bad example + good example)
├── ocp/
│   └── OCP.kt                     # Open/Closed Principle (bad example + good example)
├── lsp/
│   └── LSP.kt                     # Liskov Substitution Principle (bad example + good example)
├── isp/
│   └── ISP.kt                     # Interface Segregation Principle (bad example + good example)
└── dip/
    └── DIP.kt                     # Dependency Inversion Principle (bad example + good example)
```

Each principle file contains:
- **Bad Example** (first section) - Shows the problem without following the principle
- **Good Example** (second section) - Shows the solution following the principle

## 📖 Principles Explained

### 1️⃣ S — Single Responsibility Principle (SRP)

**Definition:** A class should have only one reason to change, i.e., it should do one thing only.

#### ❌ Without SRP

The `NotesManager` class handles multiple responsibilities:
- Database operations (save, delete)
- Sharing functionality
- Printing functionality

**Problems:**
- If printing logic changes, the entire class is affected
- If sharing logic changes, the entire class is affected
- Hard to test individual functionalities
- Difficult to maintain and extend

#### ✅ With SRP

Each class has a single, well-defined responsibility:
- `NoteRepository` - handles database operations
- `NoteSharingService` - handles sharing functionality
- `NotePrinter` - handles printing functionality

**Benefits:**
- Each class has only one reason to change
- Easier to test individual components
- Better maintainability and readability
- Changes to one functionality don't affect others

---

### 2️⃣ O — Open/Closed Principle (OCP)

**Definition:** Classes should be open for extension but closed for modification. You should extend behavior without changing existing code.

#### ❌ Without OCP

The `NoteExporter` class requires modification to add new export formats. Every new type requires editing the class.

**Problems:**
- Every new export type requires editing this class
- Risk of breaking existing functionality when adding new features
- Violates the principle: "Open for extension, closed for modification"
- Hard to maintain as the number of formats grows

#### ✅ With OCP

Uses the Strategy pattern with `NoteExportStrategy` interface. New export types can be added by implementing the interface.

**Benefits:**
- New export types can be added without modifying existing code
- Existing code remains unchanged and stable
- Follows the principle: "Open for extension, closed for modification"
- Easy to add new formats by implementing the interface

---

### 3️⃣ L — Liskov Substitution Principle (LSP)

**Definition:** Derived classes should be replaceable with their base class without breaking the program.

#### ❌ Without LSP

`EncryptedNote` extends `Note` but throws an exception in the `save()` method, breaking the base class contract.

**Problems:**
- `EncryptedNote` cannot be used as a substitute for `Note`
- Code expecting `Note` might break with `EncryptedNote`
- Throwing exception breaks the expected behavior
- Violates the principle: "Subtypes must be substitutable for their base types"

#### ✅ With LSP

Uses `Savable` interface. Both `PlainNote` and `EncryptedNote` implement it correctly without breaking the contract.

**Benefits:**
- Any `Savable` object can be used interchangeably
- No runtime errors when substituting implementations
- Follows the principle: "Subtypes must be substitutable for their base types"
- Safe polymorphism and code reusability

---

### 4️⃣ I — Interface Segregation Principle (ISP)

**Definition:** Clients should not be forced to implement interfaces they don't use.

#### ❌ Without ISP

The `NoteActions` interface forces all implementing classes to implement `save()`, `share()`, and `print()` methods, even if they don't need all of them.

**Problems:**
- `LocalNote` is forced to implement `share()` and `print()` even if not needed
- Violates the principle: "Clients should not be forced to depend on methods they don't use"
- Leads to empty implementations or throwing exceptions
- Creates unnecessary coupling

#### ✅ With ISP

Split the large interface into smaller, focused interfaces: `Saveable`, `Shareable`, and `Printable`.

**Benefits:**
- Classes implement only what they need
- No forced empty implementations or exceptions
- Follows the principle: "Clients should not be forced to depend on methods they don't use"
- Better separation of concerns and cleaner design

---

### 5️⃣ D — Dependency Inversion Principle (DIP)

**Definition:** High-level modules should not depend on low-level modules, both should depend on abstractions.

#### ❌ Without DIP

`NotesViewModel` directly depends on the concrete `NoteRepository` class.

**Problems:**
- `NotesViewModel` is tightly coupled to `NoteRepository`
- Hard to swap repository implementation (e.g., remote DB)
- Difficult to test (cannot mock repository)
- Violates the principle: "Depend on abstractions, not concretions"
- Changes in `NoteRepository` directly affect `NotesViewModel`

#### ✅ With DIP

Both `NotesViewModel` and repositories depend on `NoteRepositoryInterface` abstraction.

**Benefits:**
- `ViewModel` depends on abstraction, not concrete implementation
- Repositories can be swapped easily (local/remote) without changing `ViewModel`
- Easy to test with mock repositories
- Follows the principle: "Depend on abstractions, not concretions"
- Flexible and maintainable architecture

---

## 📊 Summary Table

| Principle | Without SOLID | With SOLID | Benefit |
|-----------|---------------|------------|---------|
| **SRP** | One class does everything | Each class has one responsibility | Easier maintenance & testing |
| **OCP** | Modify class to add features | Extend via new classes | Less risk, more flexible |
| **LSP** | Subclasses break parent expectations | Subclasses follow base class contracts | Safer polymorphism |
| **ISP** | Classes implement unnecessary methods | Interfaces are small & focused | Cleaner & modular design |
| **DIP** | High-level depends on low-level | Both depend on abstractions | Flexible & testable code |

## 🚀 How to Use

1. Clone this repository
2. Open the project in Android Studio
3. Navigate through each principle folder to see before/after examples
4. Compare the implementations to understand the benefits of applying SOLID principles

## 📝 Key Takeaways

- **SRP**: One class, one responsibility
- **OCP**: Extend, don't modify
- **LSP**: Subtypes must be substitutable
- **ISP**: Small, focused interfaces
- **DIP**: Depend on abstractions

## 🤝 Contributing

Feel free to submit issues or pull requests to improve this project.

## 📄 License

This project is open source and available for educational purposes.

---

**Happy Learning! 🎓**

