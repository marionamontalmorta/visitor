# Visitor Pattern – Document Exporter

Software Architecture exercise (Master, UPC). A Java application that represents a document independently of its output format and exports it to **HTML** and **Markdown** using the **Visitor** design pattern.

## Project structure

```
visitor/
├── pom.xml                         Maven build (Java 17, JUnit 5)
├── src/main/java/
│   ├── DocumentElement.java        Element interface (accept)
│   ├── DocumentVisitor.java        Visitor interface (one visit per element)
│   ├── Heading.java                Concrete elements
│   ├── Paragraph.java
│   ├── Image.java
│   ├── BulletList.java
│   ├── Document.java               Object structure (ordered list of elements)
│   ├── HtmlExportVisitor.java      Concrete visitor: HTML export
│   ├── MarkdownExportVisitor.java  Concrete visitor: Markdown export
│   └── Main.java                   Example document + both exports
├── src/test/java/                  JUnit 5 tests
└── docs/
    ├── Exercise Visitor Pattern Mariona Montal.pdf       Written explanation of the design
    ├── Class Diagram.png                                 UML class diagram
    └── Class Diagram.puml                                UML source (PlantUML)
```

## Design

- Every element implements `DocumentElement` and only contains data, getters and `accept(visitor)`, which calls `visitor.visit(this)`.
- `Document` stores the elements in insertion order and applies a `DocumentVisitor` to each of them. It does not know the concrete exporters.
- Each exporter is a `DocumentVisitor`. It builds one text block per element and joins them in `export(Document)`, which clears the previous result first, so repeated exports never accumulate content.
- Double dispatch (`accept` + `visit(this)`) selects the behaviour from both the element type and the visitor type, without `instanceof` or reflection.
- A new operation only needs a new `DocumentVisitor` implementation. A new element type needs a new `visit` method in the interface and in every visitor.


## How to run

Run the example (prints the HTML and Markdown exports):

```
mvn compile
java -cp target/classes Main
```

Run the tests:

```
mvn test
```

In IntelliJ IDEA: open the project, run `Main` with the green ▶ button, and run the tests with right click on `src/test/java` > **Run 'All Tests'**.

## Usage

```java
Document document = new Document();
document.add(new Heading("Design Patterns", 1));
document.add(new Paragraph("Design patterns provide reusable solutions."));

String html = new HtmlExportVisitor().export(document);
String markdown = new MarkdownExportVisitor().export(document);
```

## Author

Mariona Montal
