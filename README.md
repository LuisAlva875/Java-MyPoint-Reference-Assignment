# Java MyPoint Reference Assignment

## Description

This project implements a simple `MyPoint` class in Java to represent a point in a two-dimensional coordinate system.

The project demonstrates the use of:

- Classes and objects
- Constructors
- Public attributes
- Getter methods
- Method overriding through `toString()`
- Object references in Java
- Reference aliasing

The `TestMyPoint` class creates two `MyPoint` objects, `start` and `end`, and then assigns the reference of `end` to another variable called `stray`. The program demonstrates how modifying `stray` also modifies the object referenced by `end`.

## Project Objective

The main objective of this exercise is to demonstrate how object references work in Java.

The program creates two independent objects:

```text
start -> MyPoint(10, 10)
end   -> MyPoint(20, 30)
```

Then the following assignment is performed:

```java
MyPoint stray = end;
```

After this assignment, `stray` and `end` reference the same object.

Therefore, modifying:

```java
stray.x = 30;
stray.y = 40;
```

also changes the values observed through `end`.

## Project Structure

```text
Java-MyPoint-Reference-Assignment/
│
├── README.md
├── LICENSE
├── src/
│   └── principal/
│       ├── MyPoint.java
│       └── TestMyPoint.java
│
└── assets/
    └── images/
        ├── mypoint_initial_values.jpg
        └── mypoint_reference_aliasing.jpg
```

## Classes

### MyPoint

The `MyPoint` class represents a point using two integer coordinates:

```java
public int x;
public int y;
```

It includes:

- A constructor to initialize the coordinates.
- `getX()` to obtain the X coordinate.
- `getY()` to obtain the Y coordinate.
- `toString()` to represent the point in `[x,y]` format.

Example:

```java
MyPoint point = new MyPoint(10, 10);
```

The object represents:

```text
[10,10]
```

### TestMyPoint

The `TestMyPoint` class contains the `main` method and is responsible for testing the behavior of the `MyPoint` class.

It creates the following objects:

```java
MyPoint start = new MyPoint(10,10);
MyPoint end = new MyPoint(20,30);
```

The program then creates another reference:

```java
MyPoint stray = end;
```

At this point, `stray` does not contain a new `MyPoint` object. Instead, it references the same object as `end`.

When the following values are modified:

```java
stray.x = 30;
stray.y = 40;
```

the values of `end` are also changed because both variables reference the same object.

## Program Execution

### Initial Object Values

The program initially creates:

```text
start = [10,10]
end   = [20,30]
```

![Initial MyPoint Values](assets/images/mypoint_initial_values.jpg)

### Reference Aliasing

After executing:

```java
MyPoint stray = end;
```

the variables `end` and `stray` reference the same `MyPoint` object.

The program then modifies `stray`:

```java
stray.x = 30;
stray.y = 40;
```

As a result, both references show the modified object:

```text
end   = [30,40]
stray = [30,40]
```

![MyPoint Reference Aliasing](assets/images/mypoint_reference_aliasing.jpg)

## Expected Output

The program produces output similar to:

```text
El valor de start es: [10,10]
El valor de end es: [20,30]

El valor de start es: [10,10]
El valor de end es: [30,40]
El valor de stray es: [30,40]
```

## Concepts Demonstrated

### Object Creation

Objects are created using the `new` keyword:

```java
MyPoint start = new MyPoint(10,10);
MyPoint end = new MyPoint(20,30);
```

### Constructors

The constructor initializes the coordinates:

```java
public MyPoint(int a, int b){
    x = a;
    y = b;
}
```

### Getter Methods

The class provides methods for accessing the coordinates:

```java
public int getX(){
    return x;
}

public int getY(){
    return y;
}
```

### String Representation

The `toString()` method provides a readable representation of the object:

```java
public String toString(){
    return "[" + x + "," + y + "]";
}
```

### Object References

The statement:

```java
MyPoint stray = end;
```

creates another reference to the same object.

Conceptually:

```text
end ──────┐
          │
          ▼
       MyPoint
       x = 20
       y = 30
          ▲
          │
stray ────┘
```

After modifying `stray`:

```java
stray.x = 30;
stray.y = 40;
```

the object becomes:

```text
end ──────┐
          │
          ▼
       MyPoint
       x = 30
       y = 40
          ▲
          │
stray ────┘
```

This demonstrates that assigning an object reference does not create a new independent object.

## Technologies

- Java
- Object-Oriented Programming
- Classes and Objects
- Object References

## How to Run

Compile the Java source files:

```bash
javac -d out src/principal/MyPoint.java src/principal/TestMyPoint.java
```

Run the program:

```bash
java -cp out principal.TestMyPoint
```

## Notes

This project is an academic exercise focused on understanding Java object references and basic object-oriented programming concepts.

The implementation intentionally keeps the original structure of the exercise, including the public attributes and the direct manipulation of the referenced object.

## Author

Luis Alva

## License

This project is licensed under the MIT License.
