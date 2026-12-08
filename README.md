<img width="1320" height="768" alt="Registering incident" src="https://github.com/user-attachments/assets/d866c5f6-c9a9-4a78-a018-30b3673ab2b7" />
<img width="1320" height="768" alt="Registering incident" src="https://github.com/user-attachments/assets/a6cc443b-4ce3-441e-bf1f-d7af41a2237b" />
Rapid Aid is a Java-based console application developed as part of a university module project.

The project focuses on managing emergency incidents by allowing users to register incidents, calculate priority levels, monitor available response resources, and update assigned units.

Features:

Register medical and fire emergencies.

View individual incident details.

Calculate incident priority scores.

Categorise incidents as Routine, Urgent, or Critical.

Update the number of assigned response units.

Check resource availability.

Generate priority reports.

View all registered incidents.

Technologies Used

Java 17

Maven

Object-Oriented Programming (OOP)

Project Structure

EmergencyIncident.java – Abstract base class containing shared incident information and calculations.

MedicalIncident.java – Handles medical emergency incidents.

FireIncident.java – Handles fire emergency incidents.

Java_Project.java – Main application and menu system.

Running the Project

You will need Java 17 and Maven installed.

Clone the repository:

git clone https://github.com/BlazingRex/RapidAid-Java-project-.git

Navigate into the project directory:

cd RapidAid-Java-project-

Run the application using Maven:

mvn compile exec:java

Academic Background

This application was developed as a university assignment for a module. It provided practical experience with Java programming, object-oriented design, inheritance, abstract classes, input validation, and basic data management.

Note

This is an academic project. Incident records are stored in memory while the application is running and are not permanently saved.
