# Contact Management System

A desktop application for managing personal and work contacts, written in **Java 21** with **Swing**. It is a Software Engineering course project that applies the **SOLID principles** and six **design patterns** in an MVC structure.

## Project Idea

The user can add, edit, delete and search contacts from a single window. Each contact has an ID, name, phone, email and a category (Family, Friends, Work or Other). Contacts are saved to a local file, `contacts.dat`, and loaded again the next time the application starts.

![Main window](docs/screenshots/main-window.png)

### Features

- **Add, update and delete** contacts, with a confirmation before deleting
- **Search** by name or phone, optionally combined with a category
- **Validation**: all fields are required, the phone must have 7 to 15 digits, and the email must have a valid shape
- **No duplicate phone numbers**
- **Safe saving**: data is written to a temporary file first, so a failed write does not damage the old data

![Search by name and category](docs/screenshots/search.png)

## Architecture

```text
ContactManagementWindow (View)
        |
ContactController (Controller, also an Observer)
        |
ContactManager (Singleton)
        |-- ContactFactory ------> Family / Friend / Work / Other Contact
        |-- ContactSubject ------> notifies the observers
        |-- ContactStorage
                |-- CachingStorageProxy -> FileStorageAdapter -> ObjectFile -> contacts.dat
```

| Package | Responsibility |
|---|---|
| `contactmanagementsystem` | Entry point (`main`) |
| `model` | `Contact` and its four subclasses |
| `view` | The Swing window |
| `controller` | Handles user actions |
| `singleton` | `ContactManager`, the single access point to the contacts |
| `factory` | Creates the right `Contact` subclass |
| `storage` | Saving, loading and caching |
| `observer` | Notifications when contacts change |
| `filter` | Search conditions |
| `util` | Input validation |

## Design Patterns

| Pattern | Type | Where | Why it is used |
|---|---|---|---|
| **Singleton** | Creational | `ContactManager` | The whole program must work on the same contacts. A private constructor and `getInstance()` give one manager, one cache and one observer list. |
| **Factory** (Simple Factory) | Creational | `ContactFactory` | The class to create depends on the category chosen at run time. The decision is kept in one method, `createContact()`. |
| **Adapter** | Structural | `FileStorageAdapter` | `ObjectFile` reads and writes any `Object`, but the program expects a `ContactStorage` that works with `List<Contact>`. The adapter converts between the two. |
| **Proxy** (caching) | Structural | `CachingStorageProxy` | Avoids reading the file on every refresh and search. It has the same interface as the real storage, loads the data only when needed, and clears its cache after each save. |
| **Decorator** | Structural | `FilterDecorator`, `NameFilter`, `PhoneFilter`, `CategoryFilter` | Search conditions can be combined at run time by wrapping one filter in another, starting from `AllContacts`. |
| **Observer** | Behavioral | `ContactSubject`, `ContactObserver`, `ContactController`, `ConsoleContactObserver` | When a contact changes, the table refreshes and a log line is printed, without `ContactManager` knowing the concrete observer classes. |

Example of the Decorator, searching for a name inside one category:

```java
ContactFilter filter = new AllContacts();
filter = new CategoryFilter(filter, "Work");
filter = new NameFilter(filter, "ahmed");
List<Contact> results = filter.apply(manager.getAllContacts());
```

## SOLID Principles

| Principle | Where | How it is applied |
|---|---|---|
| **S** - Single Responsibility | `ContactValidator`, `ObjectFile`, `CachingStorageProxy`, `ContactManagementWindow` | Validation, file access, caching and the user interface are each in their own class. |
| **O** - Open/Closed | `filter` package | A new search condition is a new class that extends `FilterDecorator`. The existing filters are not modified. |
| **L** - Liskov Substitution | `Contact` subclasses, `ContactStorage` implementations | Any subclass works wherever `Contact` is expected, and `CachingStorageProxy` can stand in for `FileStorageAdapter`. |
| **I** - Interface Segregation | `ContactStorage`, `ContactFilter` | The interfaces are small: `ContactStorage` has only `load()` and `save()`, and `ContactFilter` has only `apply()`. |
| **D** - Dependency Inversion | `ContactManager`, `CachingStorageProxy` | Both use the `ContactStorage` interface instead of a concrete class. `CachingStorageProxy` receives it through its constructor. |

**Known trade-offs**

- `ContactManager` chooses the concrete storage classes in its private constructor. This is the one place where it depends on them directly.
- Adding a new category needs a new `Contact` subclass, a new case in `ContactFactory` and a new option in the window.

## How to Run

Requires **JDK 21** or later.

**NetBeans**

1. Clone or download this repository.
2. Choose **File > Open Project** and select the project folder.
3. Press **F6** to run.

**Command line**, from the project folder:

```bash
javac -d build/classes -sourcepath src src/contactmanagementsystem/ContactManagementSystem.java
java -cp build/classes contactmanagementsystem.ContactManagementSystem
```

## Team Members

- Mohamed Bakr Saad
- Mahmoud Mohamed Ali
- Mariam Ashraf Mohamed
- Omnia Ehab Rabie
- Mariam Sayed Yousef
