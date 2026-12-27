# What can go inside a Java class

A class body can contain only these five kinds of members:

| Member | Belongs to | When it runs / is created | Example |
|---|---|---|---|
| **Static variable** | The class (one shared copy) | When the class is first loaded | `static int count;` |
| **Instance variable** | Each object (its own copy) | Each time you write `new` | `String name;` |
| **Static method** | The class; call as `ClassName.method()` | When you call it | `static void showCount()` |
| **Instance method** | An object; call as `obj.method()` | When you call it | `void greet()` |
| **Constructor** | An object; same name as the class, no return type | Each time you write `new` | `Student(String name)` |
| **Static block** | The class | Once, when the class loads (before `main`) | `static { ... }` |
| **Instance block** | Each object | On every `new`, just **before** the constructor body | `{ ... }` |
| **Nested / inner class** | The outer class | When used | `static class Address { }` |

Statements like `System.out.println(...)` or `if` can't be written directly in the class body. They have to go inside a method, a constructor or a block.

## Execution order
1. Static variables and static blocks run **once**, top to bottom, when the class loads.
2. `main` starts.
3. On every `new`: instance variables and instance blocks run, top to bottom, and then the constructor body runs.

## Rules worth remembering
- A static method **cannot** use instance variables or `this` directly, because there is no object yet. It can only use them through an object, for example `s1.name`.
- An instance method **can** use both static and instance members.
- If you write no constructor, Java adds a default no-argument one. Once you write any constructor, the default one is no longer added.
- `this(...)` calls another constructor of the same class and must be the first line.
- Local variables (inside methods) have **no default value**. Instance and static variables do: 0, false or null.

## Spring Boot connection
- Static is used for constants (`static final`) and utility methods.
- Spring creates **objects** (beans) through constructors. That's why constructor injection, `public OrderService(OrderRepository repo)`, is the standard pattern you'll see in microservices.
