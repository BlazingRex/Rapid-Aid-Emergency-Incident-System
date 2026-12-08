/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.java_project;

/**
 *
 * @author emmanuel
 */
public class FireIncident extends EmergencyIncident {
    public FireIncident (String incidentID, String location, int peopleAffected, int severity, double responseTime, int assignedUnits)
    {
       super(incidentID, location, peopleAffected, severity, responseTime, assignedUnits); 
    }
    
    @Override
    public int getRequiredUnits()
    {
        return 4;
    }
    
    @Override
    public String getEmergencyType()
    {
        return "Fire Emergency";
    }
}
