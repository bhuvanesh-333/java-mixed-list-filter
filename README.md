# Java Mixed List Filter

This is a simple Java program that demonstrates how to store **integers and strings** in a single `List<Object>` and then print them separately using `instanceof`.

## Features

- Uses `List<Object>` to store multiple data types.
- Adds both `Integer` and `String` values to the list.
- Iterates over the list and:
  - Prints only integers in one loop.
  - Prints only strings in another loop.

## Code

package Simple;

import java.util.ArrayList;
import java.util.List;

public class IntString {
public static void main(String[] args) {

text
    // Step 1: Create a list that can store any type
    List<Object> list = new ArrayList<>();

    // Step 2: Add integers and strings
    list.add(10);
    list.add("Apple");
    list.add(20);
    list.add("Banana");
    list.add(30);
    list.add("Orange");

    // Step 3: Print Integers
    System.out.println("Integers in the list:");
    for (Object obj : list) {
        if (obj instanceof Integer) {
            System.out.println(obj);
        }
    }

    // Step 4: Print Strings
    System.out.println("\nStrings in the list:");
    for (Object obj : list) {
        if (obj instanceof String) {
            System.out.println(obj);
        }
    }
}
}

text

## How to run

1. Clone the repository:
git clone https://github.com/<your-username>/java-mixed-list-filter.git

text
2. Open the project in your IDE (IntelliJ, Eclipse, VS Code, etc.).
3. Make sure the folder structure matches the package:
- `src/Simple/IntString.java` (or adjust the package name).
4. Compile and run:
javac Simple/IntString.java
java Simple.IntString

text

## Sample output

Integers in the list:
10
20
30

Strings in the list:
Apple
Banana
Orange

text

## Purpose

This mini example can be used to:

- Understand how `List<Object>` works in Java.
- Practice using `instanceof` to filter elements by type.
- Serve as a beginner-friendly demo for collections and mixed-type lists.
