# WhichsApp

A messaging-app simulator written in Java with a Swing interface, built for a university object-oriented programming course. You can keep a phonebook of contacts and send three kinds of messages between them: text, links and images.

![WhichsApp main menu](docs/screenshot.png)

## Features

- **Contacts:** add a contact (first name, last name, mobile), view the phonebook and search by first name. Empty fields are rejected.
- **Messages:** send a text, link or image message between two saved contacts and view every message sent. Sending to someone who isn't in the phonebook shows an error.
- **Theme:** switch between dark and light mode.

## OOP design

| Class | Role |
| --- | --- |
| `Person` | Base class: ID, name, date of birth, height, weight and a BMI calculation |
| `Contact` | Extends `Person` with mobile, email and postal address |
| `Message` (abstract) | Sender, receiver and content shared by every message |
| `Text`, `Link`, `Image` | Extend `Message`; `Link` and `Image` add a URL and override `toString()` |
| `Operations` (interface) | The `send(Message)` operation, implemented by `WhichsApp` |
| `Date` | Simple date class |
| `WhichsApp` | Entry point and Swing interface |

This shows inheritance, an abstract class, an interface, polymorphism and encapsulation.

## Run it

You need a Java JDK (version 8 or later).

```bash
javac -d build src/*.java
java -cp build WhichsApp
```
