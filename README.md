# LibraryManager

**Name:** [DHALE RIC R. ABARQUEZ]
**Section:** [G7]

A desktop library catalog built with Java Swing. You can add, edit, delete, search, borrow and return books and magazines, sort the table, and save or load the library from a text file.

## Features

- **Add, edit and delete** books and magazines using the form at the top of the window
- **Input validation:** empty fields, letters in the year, years outside 1450 to the current year, and invalid issue numbers all show an error popup instead of crashing
- **Search** by title or author (Enter key or the Search button), and **Reset** to show everything again
- **Borrow and return** books with the borrower's name. Magazines are reference only and can't be borrowed
- **Sortable table:** click any column header to sort (ID and Year sort as numbers)
- **File menu:** File > Save, File > Load and File > Exit, with overwrite and replace confirmations
- **Error handling for files:** a missing file or a bad line shows an error popup and leaves the library unchanged

## How to Run

**In IntelliJ**

1. Open the `LibraryManager` folder as a project (JDK 17 or newer).
2. Open `src/com/library/Main.java`.
3. Click the green Run button next to `main`.

**From the command line** (run these inside the project folder)

```
mkdir bin
javac -d bin src\com\library\Main.java src\com\library\model\*.java src\com\library\service\*.java src\com\library\ui\*.java
java -cp bin com.library.Main
```

The program starts with 9 sample books and 1 magazine so the table isn't empty.

## Screenshots

![Library Manager - Screenshot 1](docs/LM1.png)

![Library Manager - Screenshot 2](docs/LM2.png)

![Library Manager - Screenshot 3](docs/LM3.png)

![Library Manager - Screenshot 4](docs/LM4.png)

## UML Class Diagram

![UML Class Diagram](docs/UML.png)

## Project Structure

```
LibraryManager/
+-- src/com/library/
|   +-- Main.java
|   +-- model/
|   |   +-- LibraryItem.java     (abstract)
|   |   +-- Borrowable.java      (interface)
|   |   +-- Book.java
|   |   +-- Magazine.java
|   +-- service/
|   |   +-- Library.java         (ArrayList manager, search, save/load)
|   +-- ui/
|       +-- MainFrame.java       (main window)
|       +-- ItemFormPanel.java   (add/edit form)
+-- docs/
|   +-- uml.png
|   +-- screenshot.png
+-- .gitignore
+-- README.md
```

## Save File Format

Save writes a plain text file with one item per line, separated by tabs:

```
BOOK    title    year    author    genre    borrowed(true/false)    borrower
MAGAZINE    title    year    issueNumber
```

## Testing

| Test | Expected result | Result |
|---|---|---|
| Empty title | "Title cannot be empty." popup | Pass |
| Empty author | "Author cannot be empty." popup | Pass |
| Letters in Year | "Year must be a whole number." popup | Pass |
| Year 1200 | "Year must be between 1450 and 2026." popup | Pass |
| Edit, Delete, Borrow or Return with nothing selected | Warning popup | Pass |
| Borrow a magazine | "Magazines are reference only." | Pass |
| Borrow an already borrowed book | "This book is already borrowed." | Pass |
| Load a file with a bad line | File Error popup, library unchanged | Pass |

## Reflection

[Making the GUI was easily the hardest part of this project for me. Swing layouts, event listeners, JTable models, and wiring buttons to update the screen properly, I had to figure most of it out while putting together MainFrame and ItemFormPanel. Connecting the form inputs, table selection, search bar, file dialogs, and bug fixes like getting magazine editing to work, rolling back failed edits so fields wouldn't stay half changed, keeping the search filter after updates, and preserving item IDs across save/load without breaking anything took a lot of trial and error. I also had to figure out lambda expressions, since the event listeners use them, like typeBox.addActionListener(e -> updateFields());. A lambda is a shorter way of writing the code that runs when something happens, so I didn't need to write a whole separate ActionListener class for every button. The e is the event object that Swing passes in, and the code after the arrow runs whenever that event fires. Honestly, what I mostly learned from this build was just relearning concepts I had already gone through before so I could actually finish the project and knowing myself, because I'm done, I'll forget everything that I have learned, but if there's another project, even though I forgot the concept, I can re-familiarize myself with how to do it. Still, revisiting the fundamentals, catching those bugs while testing, and running everything until the program worked helped me connect how the backend logic talks to the user interface, and big thanks to GeeksforGeeks, W3Schools, the Oracle Java Docs, and Java GUI Tutorial #44 - Creating A Table In Java GUI Using JTable Class And Methods by Career & Tech HQ also thanks for all CodeChum AnimalArray (Reviewer 2) for carrying me through the syntax and Swing parts I couldn't remember or figure out on my own.

As for the OOP principles, all four are built right into how the project works. For encapsulation, I kept fields like title, year, author, genre, issueNumber, borrowed, and whoBorrowed private, put checks inside the setters and constructors, and made Library.getAll() return a copy of the list so other classes can't mess with the actual data directly. For inheritance, Book and Magazine extend LibraryItem so they share the same id, title, and year, while adding their own fields like author and genre for books or issueNumber for magazines. Polymorphism shows up when Library stores both Book and Magazine inside one ArrayList<LibraryItem>, when both classes override getDetails() and toString() to format their info differently, and when methods like Library.update(...) and MainFrame.refresh(...) use overloading to handle different inputs. Lastly, abstraction is used through the abstract LibraryItem class and its abstract getDetails() method, along with the Borrowable interface (borrow, returnItem, isBorrowed), which lets MainFrame handle borrowing and returning without needing to care about how Book tracks it inside.]
