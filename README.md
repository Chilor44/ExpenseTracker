README - Expense Tracker (Java SE Project)

Application Overview and Functionality

The Expense Tracker is a command-line Java application that allows users to manage personal expenses. It supports adding expenses with description, amount, date, and category. Users can list all expenses, filter by category, sort expenses by amount or date, and export expenses in either CSV or JSON format. The application includes secure input handling, logging, and exception shielding. It is designed with modular architecture, uses modern Java 21 features, and was built as a university final project to showcase object-oriented design and secure software development practices.

Technologies and Patterns Used, with Justification

* Java 21: Selected for its support of modern language features such as enhanced switch statements, var inference, and List.toList(). It allows clean, expressive, and future-proof code.
* Maven: Used for dependency management and build lifecycle support. Ensures a reproducible and clean project structure.
* JUnit 5: Used for unit testing due to its modular architecture and expressive API compared to JUnit 4.
* Java Collections and Generics: Core to storing and manipulating expenses, categories, and reports.
* Java I/O: Used to write CSV and JSON exports via BufferedWriter.
* Logger (java.util.logging): Used to log operational details and errors without exposing them to the user.
* Stream API and Lambdas: Used to implement filtering by category, sorting expenses by amount or date, and generating summaries.

Design Patterns:

* Factory Pattern: Implemented in ExporterFactory to generate the appropriate exporter (CSV or JSON).
* Composite Pattern: Implemented in CategoryTree to allow nested category hierarchies.
* Iterator Pattern: Custom iterator implemented to traverse expenses. ExpenseManager also implements Iterable.
* Exception Shielding: All user-facing operations catch and log exceptions. Stack traces are never shown to users.

Design Decisions

* Layered Architecture: Separation into app (UI), service (logic), model (data), and export (strategy).
* CLI-Only UI: A command-line interface was chosen for simplicity and to focus on core logic and patterns.
* Security: Input sanitization, exception shielding, and output path validation were incorporated from the beginning.
* Modern Java: All logic was written to take advantage of Java 21 syntax and capabilities.

-----------------UML Diagrams---------------------------------------

Class Diagram:

* Expense, Category, CategoryTree (model)
* ExpenseManager, ExpenseIterator (service)
* Exporter interface, CSVExporter, JSONExporter, ExporterFactory (export)

Architectural Diagram:

* ExpenseApp depends on service
* Service depends on model and export
* Export depends on model

UML diagrams are available as image

-----------------Setup and Execution Instructions------------------------------

Requirements:

* Java 21 installed and JAVA\_HOME set
* Maven 3.8 or later

Steps:

1. Open a terminal in the project folder
2. Compile the project: mvn clean compile
3. Run the application: mvn --% exec:java -Dexec.mainClass=com.epicode.app.ExpenseApp
4. Run tests: mvn test

-----------------Known Limitations and Future Work-----------------------------

Known Limitations:

* All data is in memory; no persistence is used.
* No UI; command-line only.
* Filtering is only by category (not by date or keyword).
* No multi-user support or authentication.

Future Improvements:

* Add persistent storage (JSON, XML, or database)
* Build a JavaFX GUI
* Add additional filters (by date, amount range)
* Generate formatted reports using a builder pattern
* Add support for PDF or XML export
* Add internationalization and localization support

Optional Features Added:

* Stream API usage for filtering by category, sorting expenses by amount or date, and generating per-category summaries.
* Category summary feature shows total amount spent per category.
* Sorting feature allows users to sort expenses by amount or date using lambda expressions and comparators.
