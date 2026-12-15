# Slip 13 — Mobile Charger Class Adapter (Adapter Pattern)

## Question
Write a Java Program to implement an Adapter design pattern in mobile charger. Define two classes – `Volt` (to measure volts) and `Socket` (producing constant volts of 120V). Build an adapter that can produce 3 volts, 12 volts and default 120 volts. Implements Adapter pattern using Class Adapter.

## Design Pattern Used
- **Pattern Name:** Adapter Pattern — Class Adapter (Structural)
- **Intent:** Convert the 120V `Socket` interface into a `SocketAdapter` interface producing 3V, 12V, and 120V using inheritance.
- **Why this pattern:** A Class Adapter inherits directly from `Socket` (`extends Socket`) and implements `SocketAdapter`, calling `getVolt()` directly to step down voltage for mobile devices.

## Participants
- **Data Class:** `Volt` (in `AdapterPatternTest.java`)
- **Adaptee:** `Socket` (in `AdapterPatternTest.java`) — outputs constant `120V`
- **Target Interface:** `SocketAdapter` (in `AdapterPatternTest.java`) — `get120Volt()`, `get12Volt()`, `get3Volt()`
- **Class Adapter:** `SocketClassAdapterImpl` (in `AdapterPatternTest.java`)
- **Client:** `AdapterPatternTest` (`AdapterPatternTest.java`)

## UML Class Diagram
```mermaid
classDiagram
    class Volt {
        -int volts
        +getVolts() int
        +setVolts(int volts) void
    }
    class Socket {
        +getVolt() Volt
    }
    class SocketAdapter {
        <<interface>>
        +get120Volt() Volt
        +get12Volt() Volt
        +get3Volt() Volt
    }
    class SocketClassAdapterImpl {
        +get120Volt() Volt
        +get12Volt() Volt
        +get3Volt() Volt
        -convertVolt(Volt v, int divisor) Volt
    }
    Socket <|-- SocketClassAdapterImpl
    SocketAdapter <|.. SocketClassAdapterImpl
    Socket ..> Volt
```

## How to Run
```bash
cd PracticalSlips/SADP_Java/Slip13
javac AdapterPatternTest.java
java AdapterPatternTest
```

## Verified Output
```text
=== Mobile Charger Class Adapter Demo ===
v3 volts using Class Adapter   = 3V
v12 volts using Class Adapter  = 12V
v120 volts using Class Adapter = 120V
```

## Viva Questions & Answers
1. **What makes this a Class Adapter instead of an Object Adapter?**
   `SocketClassAdapterImpl` uses `extends Socket` (inheritance) rather than holding a `Socket` field (composition).
2. **Why can't Java implement a Class Adapter for two concrete classes at once?**
   Java does not support multiple class inheritance; however, a Class Adapter works when the Target (`SocketAdapter`) is an interface and the Adaptee (`Socket`) is a class.
3. **How are 12V and 3V derived from `Socket`?**
   `convertVolt(getVolt(), 10)` divides 120V by 10 to give 12V, and `convertVolt(getVolt(), 40)` divides 120V by 40 to give 3V.
4. **When would you prefer Object Adapter over Class Adapter?**
   When you need to adapt an Adaptee along with all of its subclasses, or when the Adaptee class is `final`.
