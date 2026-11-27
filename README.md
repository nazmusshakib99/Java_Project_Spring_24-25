🏥 Hospital Management System (Java Swing)

A simple Java desktop app for adding Patients and Doctors through a form and viewing their details. It's an academic project that demonstrates core OOP concepts: abstraction, inheritance, interfaces, encapsulation and polymorphism.

✨ Features
Add a Patient (name, age, ID, condition) or a Doctor (name, age, ID, specialty)
See every added record in a scrollable details area
Input fields clear automatically after each entry

🛠 Tech Stack
Java (JDK 8+) · Swing · AWT GridLayout · ArrayList (in-memory storage)

📁 Project Structure
HospitalManagementSystem/
├── Main.java          # Entry point – launches the GUI
├── HospitalGUI.java   # Main window + Add button logic
├── Person.java        # Abstract base class (name, age, getDetails())
├── Patient.java       # extends Person, implements Schedulable
├── Doctor.java        # extends Person, implements Schedulable
└── Schedulable.java   # Interface – schedule(String time)

🎓 OOP Concepts
Concept	Where
Abstraction	Person is abstract with an abstract getDetails()
Inheritance	Patient and Doctor extend Person
Interface	Both implement Schedulable
Encapsulation	private fields in Patient and Doctor
Polymorphism	ArrayList<Person> holds both types; getDetails() differs per class
