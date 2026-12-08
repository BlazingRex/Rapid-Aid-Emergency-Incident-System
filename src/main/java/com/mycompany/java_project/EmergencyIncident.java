/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.java_project;

/**
 *
 * @author emmanuel
 */
public abstract class EmergencyIncident {

    private String incidentID;
    private String location;
    private int peopleAffected;
    private int severity;
    private double responseTime;
    private int assignedUnits;

    public abstract int getRequiredUnits();
    public abstract String getEmergencyType();

    public EmergencyIncident(String incidentID, String location, int peopleAffected, int severity, double responseTime, int assignedUnits) {
        setIncidentID(incidentID);
        setLocation(location);
        setPeopleAffected(peopleAffected);
        setSeverity(severity);
        setResponseTime(responseTime);
        setAssignedUnits(assignedUnits);

    }

    public String getIncidentID() {
        return incidentID;
    }

    public void setIncidentID(String incidentID) {
        if (incidentID == null || incidentID.isBlank()) {
            throw new IllegalArgumentException("IncidentID cannot be empty");
        } else {
            this.incidentID = incidentID;
        }
    }

    public int getSeverity() {
        return severity;
    }

    public void setSeverity(int severity) {
        if (severity > 0 && severity <= 5) {
            this.severity = severity;
        } else {
            throw new IllegalArgumentException("Severity level cannot be less than 1 and cannot be more than 5");
        }
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Location Cannot be empty");
        } else {
            this.location = location;
        }
    }

    public double getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(double responseTime) {
        if (responseTime > 0) {
            this.responseTime = responseTime;
        } else {
            throw new IllegalArgumentException("Response time must greater than zero");
        }
    }

    public int getPeopleAffected() {
        return peopleAffected;
    }

    public void setPeopleAffected(int peopleAffected) {
        if (peopleAffected >= 0) {
            this.peopleAffected = peopleAffected;
        } else {
            throw new IllegalArgumentException("People Affected cannot be less than 0");
        }
    }

    public int getAssignedUnits() {
        return assignedUnits;
    }

    public void setAssignedUnits(int assignedUnits) {
        if (assignedUnits >= 0) {
            this.assignedUnits = assignedUnits;
        } else {
            throw new IllegalArgumentException("Assigned units cannot be in the negatives ");
        }
    }

    public double calculatePriorityScore() {
        double priorityScore = (severity * 20) + (peopleAffected * 2) - (responseTime / 5);
        if (priorityScore < 0) {
            return 0;
        }
        return priorityScore;
    }

    public String getResponseLevel() {
        double responseLevel = calculatePriorityScore();
        if (responseLevel < 40) {
            return "Routine";
        } else if (responseLevel >= 40 && responseLevel < 70) {
            return "Urgent";
        } else {
            return "Critical";

        }
    }

    public int calculateResourceRequirement(int availableUnits) {
        int shortage = getRequiredUnits() - availableUnits;
        if (shortage < 0) {
            return 0;
        }
        return shortage;
    }

    public int calculateResourceRequirement() {
        return calculateResourceRequirement(assignedUnits);
    }

    public String getResourceStatus() {
        if (calculateResourceRequirement() == 0) {
            return "Sufficient resources";
        } else {
            return "Insufficient resources";
        }
    }

}

