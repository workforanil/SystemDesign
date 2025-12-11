## What is single responsiblity principle (SRP)?

It states that "A class should have only ONE reason to change", meaning it should have ONE and ONLY ONE job or responsiblity.

## What is Open/Close principle (OCP)?

It states that "A class should be open for extension but closed for modification".

- means that new functionality can be added through inheritance rather than by modifying existing code.
- As existing code already tested and deployed in production, adding modification would introduce an addition task and require additional testing efforts.

## What is Liskov substitution principle (LSP)?

It states that the "object of a superclass should be replaceable with object of its subclass without breaking the application".

## What is Inheritance segregation principle (ISP)?

It states that the interfaces should be such that the client should NOT implement unnecessary functions they do not need.

## What is dependency inversion principle (DIP)?

It states that "high-level components sould not depend on low-level components directly; instead, they should depend on abstractions".

## What is Strategy design pattern?

It is a behavioural design pattern that defines multiple algorithms, encapsulates their logic in dedicated classes, and enable changing an algorithm's behaviour at runtime.

It is useful when you have multiple ways to perform a task and want to choose the approach dynamically.

