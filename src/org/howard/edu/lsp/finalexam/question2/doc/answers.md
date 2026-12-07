# Question 2 - Document Generation and Shared Registry

## Part C - Design Explanation and Justification

### Pattern Identification

I used two design patterns in my refactored implementation:
the Factory Method Pattern and the Singleton Pattern.

The Factory Method Pattern is implemented through the
abstract DocumentGenerator class. This class defines the
createDocument() method, which is implemented by
PDFDocumentGenerator, WordDocumentGenerator, and
TextDocumentGenerator.

Each concrete generator is responsible for creating its
corresponding document object. The Document interface
defines the common generate() method implemented by
PDFDocument, WordDocument, and TextDocument.

The Singleton Pattern is implemented in DocumentRegistry.
The class has a private constructor and a private static
final instance. The public getInstance() method returns
the same registry object whenever it is called.

### Design Justification

I chose the Factory Method Pattern because the original
implementation used conditional statements to determine
which document type to generate. Adding more document
formats would require modifying the existing generation
logic.

My implementation separates document creation from
document generation. Each concrete generator creates
its own document type, while the abstract DocumentGenerator
class handles the common generation process.

I chose the Singleton Pattern because the original
implementation allowed different generators to maintain
separate document counts. This did not satisfy the
requirement for an application-wide document count.

By making the DocumentRegistry constructor private,
application code cannot directly create additional
registry instances. Every generator accesses the same
registry through getInstance().

### How the Patterns Work Together

When generate() is called on a DocumentGenerator,
the appropriate document object is created through
createDocument(). The document's generate() method
is then executed using polymorphism.

After successful generation, recordDocument() is called
on the shared DocumentRegistry instance.

This ensures that each successful generation increments
the shared count exactly once. If document creation or
generation fails by throwing an exception, the count
is not incremented.

The Factory Method Pattern provides flexibility in
document creation, while the Singleton Pattern ensures
that all generators maintain a consistent document count.

## Part D - Requirements Evolution

To introduce HTML and CSV document formats, I would
make the following additions:

1. Create an HTMLDocument class that implements the
   Document interface and overrides generate() to
   provide the HTML generation behavior.

2. Create a CSVDocument class that implements the
   Document interface and overrides generate() to
   provide the CSV generation behavior.

3. Create an HTMLDocumentGenerator class that extends
   DocumentGenerator and overrides createDocument()
   to return a new HTMLDocument object.

4. Create a CSVDocumentGenerator class that extends
   DocumentGenerator and overrides createDocument()
   to return a new CSVDocument object.

5. Add JUnit tests to verify the new generation
   messages and confirm that both new generators
   contribute to the shared document count.

No modifications would be necessary in the existing
Document interface, DocumentGenerator class,
DocumentRegistry class, or existing concrete document
and generator classes.

The new generators would inherit generate() and
getDocumentCount() from DocumentGenerator. Therefore,
they would automatically use the same shared registry
as the existing generators.

Client code would only need to instantiate the
appropriate new generator when HTML or CSV generation
is required.

This demonstrates how the refactored design supports
extension without modifying existing implementations.
