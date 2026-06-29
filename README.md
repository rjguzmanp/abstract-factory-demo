# Abstract Factory Demo

Small Java demo of the Abstract Factory design pattern. The project provides platform-specific GUI components (buttons and checkboxes) for Windows and Mac using an abstract factory.

## Project structure

- `src/main/java/com/example/abstractfactory` — Java sources

Key types:
- `GUIFactory` — abstract factory interface
- `WindowsFactory`, `MacFactory` — concrete factories
- `Button`, `Checkbox` — product interfaces
- `WindowsButton`, `MacButton`, `WindowsCheckbox`, `MacCheckbox` — concrete products
- `Application` — uses a `GUIFactory` to create and paint products
- `Main` — entry point; selects a concrete factory and runs the app

## Run locally (no build tool required)

From the repository root, compile and run with the JDK:

```powershell
# Remove old compiled class files from previous builds
Get-ChildItem -Recurse -File -Include *.class | Remove-Item -Force

# Compile all Java source files under the abstractfactory package
javac -d out $(Get-ChildItem -Recurse -Path src\main\java\com\example\abstractfactory -Filter *.java | ForEach-Object { $_.FullName })

# Run the main application from the compiled output folder
java -cp out com.example.abstractfactory.app.Main
```

Expected output when using `WindowsFactory`:

```
Rendering a Windows button
Rendering a Windows checkbox
```

To run the Mac variant, edit `Main.java` and replace `new WindowsFactory()` with `new MacFactory()` then recompile.

## Git and GitHub

See `SETUP-GIT.md` for step-by-step git and GitHub instructions (local init, initial commit, and linking a remote).

---
Generated README for the Abstract Factory demo.
