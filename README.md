# Celestial Navigation System (JavaBasics_Task_159_V0.1)

## 📖 Description
This project simulates a spacecraft navigation module. It demonstrates the use of built-in Java `enum` methods to handle constant data. We explore how to retrieve the string name of a constant, its position (index) in the declaration list, and how to dynamically convert a string back into an enum constant.

## 📋 Requirements Compliance
- **Task**: Manage celestial bodies using `enum` tools.
- **Operations**:
  - Use `name()` to get the constant's identifier.
  - Use `ordinal()` to get the numeric position.
  - Use `valueOf(String)` to parse a string into an enum object.
- **Enums**: `EARTH`, `MARS`, `JUPITER`.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
- **name()**: Returns the exact name of the enum constant as a String.
- **ordinal()**: Returns the position of the constant (starting from 0). Note: Clean Code warns against relying on ordinal for business logic, but it is useful for internal indexing.
- **valueOf()**: A powerful static method that converts a String into the corresponding enum. It is case-sensitive and throws an exception if the string doesn't match.

## 📋 Expected result
```text
Current target: MARS
Target index: 1
New navigation target set to: JUPITER
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    ├── CelestialBody.java
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public enum CelestialBody {
    EARTH,
    MARS,
    JUPITER
}
```
```java
package com.yurii.pavlenko;

public class Solution {
    public static void main(String[] args) {

        CelestialBody currentTarget = CelestialBody.MARS;

        String planetName = currentTarget.name();
        System.out.println("Current target: " + planetName);

        int planetIndex = currentTarget.ordinal();
        System.out.println("Target index: " + planetIndex);

        String commandFromCenter = "JUPITER";
        CelestialBody newTarget = CelestialBody.valueOf(commandFromCenter);

        System.out.println("New navigation target set to: " + newTarget);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
