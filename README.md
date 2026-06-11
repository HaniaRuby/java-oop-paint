# Java Vector Paint Application

A desktop vector-drawing canvas application built utilizing Java Swing and AWT graphics primitives. The project is designed around fundamental Object-Oriented Programming (OOP) architectures, leveraging inheritance and polymorphism to handle real-time rendering layers dynamically.

## 🎨 Application Architecture & Layout

The application decouples interface logic and mouse motion telemetry from concrete drawing entities:

* **`Main.java`**: The primary executable driver that bootstraps the main application window frame (`JFrame`), sets its dimensions to 1100x700, and injects the primary drawing layer panel.
* **`MyPanel.java`**: The core operational surface inheriting from `JPanel`. It implements both `MouseListener` and `MouseMotionListener` to track drawing click-and-drag coordinates (`x1, y1` to `x2, y2`) and hosts structural UI triggers like checkbox states for filling or dotting lines.
* **`Shape.java`**: An abstract base class defining geometric fields and the lifecycle contract method `public abstract void draw(Graphics g);`.

### Polymorphic Drawing Engines

Concrete custom shapes inherit from `Shape` and override the drawing context to alter rendering outputs:

* **`Line`**: Utilizes standard graphics paths. Includes advanced toggle processing to transform solid vectors into custom dashed trajectories (`BasicStroke` dash arrays).
* **`Rectangle`**: Computes dimension bounds to support both standard framing configurations (`drawRect`) and solid color-fills (`fillRect`).
* **`Oval`**: Adapts focal point calculations to accurately render bounding curves and solid ellipses.

---

## 📂 Repository Tree Structure

Organize your workspace with this clean structure to separate local metadata files out of source views:

```text
├── data/                       # Optional: Asset directory for screenshots or design blueprints
├── src/                        # Production application layers
│   └── paintproject/           # Code Package
│       ├── Main.java
│       ├── MyPanel.java
│       ├── Shape.java
│       ├── Line.java
│       ├── Rectangle.java
│       └── Oval.java
├── build.xml                   # Master Ant compilation script
├── manifest.mf                 # App compilation metadata properties
├── .gitignore                  # Excludes local caches (build/, dist/, nbproject/)
└── README.md                   # System documentation

```

---

## Compilation & Local Run Controls

### Execution Requirements

* **Runtime Environment**: Java Development Kit (JDK) 8 or modern alternatives.
* **Build Engine**: Apache Ant or any standard Java IDE (NetBeans, IntelliJ IDEA, Eclipse).

### Running from Terminal

Compile and initialize the desktop interface via the command-line interface using your project Ant configuration scripts:

```bash
# Compile source classes
ant compile

# Execute GUI Frame
ant run

```

---

## Core Development Best Practices Demonstrated

* **Polymorphism in Action**: The canvas viewport utilizes an `ArrayList<Shape>` collection structure. Instead of keeping isolated arrays for every category, it iterates over the base class collection uniformly, calling `next.draw(g)` to trigger runtime-specific rendering loops.
* **Real-time Double Buffering Strategy**: Coordinates track drag state properties dynamically (`drag == true`), re-evaluating shapes instantaneously on the active viewport panel state updates prior to array persistence commits.