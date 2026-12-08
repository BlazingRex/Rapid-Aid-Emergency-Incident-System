/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.java_project;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author emmanuel
 */
public class Java_Project {

    private static ArrayList<EmergencyIncident> incidents = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("=================================");
            System.out.println("RAPIDAID EMERGENCY SERVICES");
            System.out.println("=================================");
            System.out.println("1. Register incident");
            System.out.println("2. View incident");
            System.out.println("3. Update Assigned Units");
            System.out.println("4. View Priority Report");
            System.out.println("5. Check Resource status");
            System.out.println("6. View all incidents");
            System.out.println("7. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    registerIncident();
                    break;

                case 2:
                    viewIncident();
                    break;

                case 3:
                    updateAssignedUnits();
                    break;

                case 4:
                    viewPriorityReport();
                    break;

                case 5:
                    viewResourceStatus();
                    break;

                case 6:
                    viewAllIncidents();
                    break;

                case 7:
                    System.out.println("Exiting......");
                    break;

                default:
                    System.out.println("INVALID CHOICE");

            }

        } while (choice != 7);
    }

    private static void registerIncident() {
        System.out.print("Enter the IncidentID: ");
        String incidentID = input.nextLine();

        if (findIncident(incidentID) != null) {
            System.out.println("That incident has already been registered");
            return;
        }

        System.out.print("Enter location of the Incident: ");
        String location = input.nextLine();

        int peopleAffected = readInt("Enter Number of people affected; ");

        int severityLevel = readInt("Enter the severity level between 1-5: ");

        double responseTime = readDouble("Enter the estimated response time: ");

        int assignedUnits = readInt("Enter the number of response units assinged: ");

        try {
            int emergencyType = readInt("What type of Emergency was it?" + "Enter 1 for Medical Emergency and Enter 2 for Fire Emergency: ");
            EmergencyIncident incident;
            if (emergencyType == 1) {
                incident = new MedicalIncident(incidentID, location, peopleAffected, severityLevel, responseTime, assignedUnits);

            } else if (emergencyType == 2) {
                incident = new FireIncident(incidentID, location, peopleAffected, severityLevel, responseTime, assignedUnits);
            } else {
                System.out.println("Invalid option");
                return;
            }

            incidents.add(incident);
            System.out.println("Incident saved");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewIncident() {
        System.out.print("Enter IncidentID: ");
        String incidentID = input.nextLine();

        EmergencyIncident incident = findIncident(incidentID);
        if (incident == null) {
            System.out.println("Incident not found");
            return;
        }

        System.out.println("======================");
        System.out.println("Incident Details");
        System.out.println("=======================");
        System.out.println("Incident ID: " + incident.getIncidentID());
        System.out.println("Location: " + incident.getLocation());
        System.out.println("Emergency type: " + incident.getEmergencyType());
        System.out.println("People Affected: " + incident.getPeopleAffected());
        System.out.println("Severity Level: " + incident.getSeverity());
        System.out.println("Response Time(in minutes): " + incident.getResponseTime());
        System.out.println("Assigned Units: " + incident.getAssignedUnits());
        System.out.println("Required Units: " + incident.getRequiredUnits());
        System.out.printf("Priority Score: %.2f%n", incident.calculatePriorityScore());
        System.out.println("Response Level: " + incident.getResponseLevel());
        System.out.println("Resource Status: " + incident.getResourceStatus());
    }

    private static void updateAssignedUnits() {
        System.out.print("Enter IncidentID: ");
        String incidentID = input.nextLine();

        EmergencyIncident incident = findIncident(incidentID);
        if (incident == null) {
            System.out.println("Incident not found");
            return;
        }

        System.out.println("Current assigned units: " + incident.getAssignedUnits());
        int newAssignedUnits = readInt("Enter new number assigned units: ");

        try {
            incident.setAssignedUnits(newAssignedUnits);
            System.out.println("Assigned units successfully updated");
            System.out.println("Status: " + incident.getResourceStatus());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewPriorityReport() {
        System.out.println("================================");
        System.out.println("Priority Report");
        System.out.println("================================");

        System.out.print("Enter IncidentID: ");
        String incidentID = input.nextLine();

        EmergencyIncident incident = findIncident(incidentID);
        if (incident == null) {
            System.out.println("Incident not found");
            return;
        }

        System.out.println("Response Level: " + incident.getResponseLevel());
        System.out.println("Priority Score: " + incident.calculatePriorityScore());

        String responseLevel = incident.getResponseLevel();
        if (responseLevel.equals("Routine")) {
            System.out.println("The incident can be handled with normal procedures");
        } else if (responseLevel.equals("Urgent")) {
            System.out.println("The incident requires prompt attention from the response team");
        } else {
            System.out.println("Immediate response coordination is required.");
        }

    }

    private static void viewResourceStatus() {
        System.out.print("Enter Incident ID: ");
        String incidentID = input.nextLine();

        EmergencyIncident incident = findIncident(incidentID);
        if (incident == null) {
            System.out.println("Incident not found");
            return;
        }

        System.out.println("Required units: " + incident.getRequiredUnits());
        System.out.println("Assigned units: " + incident.getAssignedUnits());
        System.out.println("Additional units needed: " + incident.calculateResourceRequirement());
        System.out.println("Resources Status: " + incident.getResourceStatus());

    }

    private static void viewAllIncidents() {
        if (incidents.isEmpty()) {
            System.out.println("NO incidents have been registered");
            return;
        }

        System.out.println("=================================");
        System.out.println("All Incidents");
        System.out.println("=================================");

        System.out.printf("%-10s %-20s %-20s %8s %-10s%n", "ID", "Location", "Type", "Score", "Level");
        System.out.println("----------------------------------");
        for (EmergencyIncident incident : incidents) {
            System.out.printf("%-10s %-20s %-20s %8.2f %8s%n", incident.getIncidentID(), incident.getLocation(), incident.getEmergencyType(), incident.calculatePriorityScore(), incident.getResponseLevel());
        }

        System.out.println("================================");

    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine();
            try {
                return Integer.parseInt(text.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine();
            try {
                return Double.parseDouble(text.trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number");
            }
        }
    }

    private static EmergencyIncident findIncident(String id) {
        for (EmergencyIncident incident : incidents) {
            if (incident.getIncidentID().equalsIgnoreCase(id)) {
                return incident;
            }
        }
        return null;
    }

}
