Currency Converter

A Java-based currency converter application implemented in two versions:
Console Version – A simple text-based application.
GUI Version (JavaFX) – A graphical interface for better user experience.

Both versions use a currency conversion API to fetch real-time exchange rates.





Features
- Convert between multiple currencies using real-time exchange rates.
- Supports major global currencies.
- Two different interfaces (Console & JavaFX).
- Simple and clean codebase for easy learning.



API Key Setup
Both versions use an **exchange rate API.  
You will need an API key from [ExchangeRate API](https://www.exchangerate-api.com/) or a similar service.

Steps to Get Your API Key:
1. Go to your preferred currency API provider (e.g., [exchangerate-api.com](https://www.exchangerate-api.com/)).
2. Sign up for a free account.
3. Copy the generated API key.


Setup
1. Copy `config.example.properties` → `config.properties`
2. Put your API key in `config.properties`
3. Run the program

## Example
API_KEY=123456789abcdef


How to Run
1. Console Version
Open the project folder in your IDE or terminal.
Navigate to the console_version folder.
Compile the Java file:
   javac Main.java
Run the program:
   java Main
2. JavaFX Version
Ensure you have JavaFX SDK installed.
Navigate to the gui_version folder.
Compile the program (include JavaFX library path if needed):
  javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml Main.java
Run the program:
    java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml Main

Requirements-->
Java 8+ (JavaFX requires Java 11+ for separate SDK)
Internet connection (to fetch real-time rates)
API key from a currency conversion service

