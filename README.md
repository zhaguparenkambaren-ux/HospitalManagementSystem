# HospitalManagementSystem

A Java console application that stores patients, doctors, departments and appointments of a small fictional hospital. It practises inheritance, encapsulation, interfaces and relationships between objects.

## How to run

Java 11 or newer is required.

**IntelliJ IDEA:** open the project folder, choose an SDK in *File > Project Structure* and run `src/hospital/Main.java`. If `src` is not marked blue, right-click it and select *Mark Directory as > Sources Root*.

**Terminal**, from the project root:

```
javac -encoding UTF-8 -d out src/hospital/*.java
java -cp out hospital.Main
```

To run the tests:

```
java -cp out hospital.HospitalTest
```

## Menu

The program first prints three short demonstrations, then the menu.

| Key | Action |
|---|---|
| 1 | Display all patients |
| 2 | Display all doctors |
| 3 | Display departments and their doctors |
| 4 | Display appointments and their details |
| 5 | Find a person by ID |
| 6 | Add a patient charge |
| 7 | Pay a patient bill |
| 8 | Update a doctor's specialization |
| 0 | Exit |

At the start, patients have IDs 1-3 and doctors have IDs 4-6. Type decimals with a dot: `1500.50`.

## Classes

| File | Purpose |
|---|---|
| `Person` | Superclass with ID, name and age |
| `Patient` | Person with a diagnosis and an outstanding balance; implements `Billable` |
| `Doctor` | Person with a specialization and a salary |
| `Billable` | Interface with `addCharge` and `payBill` |
| `Department` | Name and an array of doctors |
| `Appointment` | Patient, doctor and appointment details |
| `AppointmentDetails` | Date, time and room |
| `Main` | Creates the objects and runs the menu |
| `HospitalTest` | Runs the test scenarios |

## Object-oriented concepts

**Superclasses.** `Person` is the direct superclass of `Patient` and `Doctor`. `Person` extends `Object` automatically, so `Object` is their indirect superclass. `toString()` is declared in `Object` and overridden here in `Person`, `Patient` and `Doctor`.

**Overriding.** `Main` keeps patients and doctors in one `Person[]` array and calls `displayInfo()` on each element. Java runs the version that belongs to the actual object.

**Access modifiers.**

- `private`: names, balances, salaries and other state. Subclasses read `name` and `age` through getters.
- `protected`: `Person.id`. `Patient.getPatientCode()` and `Doctor.getDoctorCode()` use it directly.
- package-private: `Person.hasId()`. `Main.findById()` calls it from the same package.
- `public`: constructors, getters, validated setters and operations.

**Validation.** Constructors replace invalid values with safe defaults. Setters, `addCharge` and `payBill` return `false` for invalid values and change nothing. The balance has no setter.

**Abstraction.** `Billable` states what can be done with a bill. `Patient` decides how.

**Relationships.**

- Aggregation: `Department` receives doctors that already exist. They do not depend on the department.
- Association: `Appointment` refers to an existing patient and doctor. When a doctor's specialization changes, the appointment shows the new value, because it refers to the same object.
- Composition: `Appointment` creates its own `AppointmentDetails` and keeps it in a `private final` field.

## UML class diagram

Underlined members are static. `~` means package-private.

![UML class diagram](docs/uml-class-diagram.png)

## Tests

Inputs, expected results and actual results are in [docs/TESTING.md](docs/TESTING.md). A full console session is in [docs/console-session.txt](docs/console-session.txt).
