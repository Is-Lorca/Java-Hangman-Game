# Java Console Hangman Game ✏️

A simple and interactive **console-based Hangman game** written in Java.  
This project allows the user to guess words letter by letter, manage custom word lists, and play multiple rounds, while practicing core Java concepts such as file handling, user input validation, exception handling, and modular design.

---

## 💻 Technologies Used

- Java  
- `Scanner` class for user input  
- `ArrayList` for dynamic data storage  
- File handling using:
  - `FileReader`
  - `BufferedReader`
  - `FileWriter`  
- `Random` class for word selection  
- Custom exception handling:
  - `CharNotALetterException`  
- Cross-platform console screen clearing using:
  - `ProcessBuilder`  
- Console output using:
  - `System.out.print`
  - `System.out.println`  
- OS detection:
  - `System.getProperty("os.name")`  
- Java Text Blocks (`"""`) for ASCII art  
- Structured exception handling:
  - `InputMismatchException`
  - `NoSuchElementException`
  - `IOException`
  - `FileNotFoundException`
  - `IndexOutOfBoundsException`
  - `InterruptedException`

---

## 📚 Project Purpose

This project was developed to practice and reinforce:

- Programming logic  
- Java syntax and structure  
- Methods and parameters  
- Loops and control flow (`while`, `do/while`, `switch`)  
- Exception handling and custom exceptions  
- File creation, reading, and writing  
- Input validation and sanitization  
- Data persistence between executions  
- Modular and reusable code design  
- Cross-platform terminal commands  
- Console-based user interface organization  

It is part of my personal Java learning portfolio and represents my progress in building interactive terminal-based applications using Java.

---

## ▶️ How It Works

1. The program displays a welcome banner and a main menu:
   - **1** : Play with default words  
   - **2** : Add your own words  
   - **3** : How to play  
   - **4** : Quit  
2. When playing:
   - A random word is selected from the word list.  
   - The word is hidden using underscores (`_`).  
   - The user guesses one letter at a time.  
3. For each guess:
   - If the letter is correct, all matching positions are revealed.  
   - If the letter is incorrect, one part of the hangman ASCII art is drawn.  
   - The letter is stored in a list of wrong guesses.  
4. The user has **6 attempts** to guess the word correctly.
5. The game ends when:
   - All letters are revealed → **Victory**  
   - The user reaches 6 wrong attempts → **Defeat**  
6. After each round:
   - The user can choose to play again with the same word list.  
   - The screen is cleared for a cleaner experience.
7. The user can also:
   - Add custom words.  
   - Choose to play only with their own words or combine them with the default list.  
   - View the game rules at any time from the menu.

---

## 📌 Features

- Console-based Hangman game  
- Random word selection  
- Progressive ASCII art hangman drawing  
- 6-attempt life system  
- Custom word list support  
- Persistent word storage using a text file  
- Option to play:
  - Only with user-defined words  
  - With both default and user-defined words  
- Input validation (letters only, no symbols or numbers)  
- Custom domain exception (`CharNotALetterException`)  
- Prevention of duplicate words  
- Cross-platform screen clearing:
  - Windows  
  - Linux  
  - macOS  
- Clean and interactive terminal interface  
- Modular code structure:
  - `Main`  
  - `CleanScreen`  
  - `FileManipulation`  
  - `CheckString`  
  - `CharNotALetterException`  

---

## 📜 Input Handling

* Only one letter is accepted per guess.
* Numbers and symbols are rejected.
* Repeated wrong letters are blocked.

---

## 🚀 How to Run

1. Make sure you have Java installed on your system.  
2. Clone this repository.  
3. Compile the program:
    ```
    javac Main.java
    ```
4. Run the program:
    ```
    java Main
    ```
5. (Optional -> First Run Only)  
   Create the word file if it does not exist by calling in the Main:
   ```
   file.createFile();
   ```
If you wish to change the default words, go to the file `FileManipulation` and search the `createFile()` method (the first method) and write the words you wish.
   
---

## ⚠️ Possible Issues

### File Path Compatibility

The project uses a relative file path:
```
src\words\words.txt
```
On non-Windows systems, you may need to adjust it to:
```
src/words/words.txt
```

### Console Screen Clearing

The program clears the terminal screen using system commands:

* On Windows: `cls`
* On Linux / macOS: `clear`

In some IDE terminals or restricted environments, screen clearing may not work properly. In that case, the game will still function normally, but the screen may not be cleared.

---

📝 Notes

This project focuses on simplicity and clarity rather than advanced game mechanics.

The main goal was to practice:

* File persistence
* Input validation
* Custom exceptions
* Modular architecture
* Cross-platform terminal behavior
* Interactive console game development

It represents an important step in learning how to design clean, maintainable, and user-friendly console applications using Java.