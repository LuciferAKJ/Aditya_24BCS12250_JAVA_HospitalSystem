package com.hospital.service;

import com.hospital.exception.DuplicatePatientException;
import com.hospital.exception.PatientNotFoundException;
import com.hospital.patient.Patient;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class HospitalService {

    private static final String FILE_NAME = "patients.txt";
    public void addPatient(Patient p) throws DuplicatePatientException 
    {
        if (patientExists(p.getPatientId())) 
        {
            throw new DuplicatePatientException(
                "Patient with ID " + p.getPatientId() + " already exists!");
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true)))
        {
            bw.write(p.toString());
            bw.newLine();
            System.out.println("Patient record added successfully.");
            if (p.getAge() > 60 && p.getDisease().equalsIgnoreCase("Heart Problem")) {
                System.out.println("*** ALERT: Priority Patient- Attention Required ***");
            }
        } 
        catch (IOException e) 
        {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
    public Patient searchPatient(int patientId) throws PatientNotFoundException
    {
        List<Patient> patients = loadAllPatients();
        for (Patient p : patients) 
        {
            if (p.getPatientId() == patientId)
            {
                return p;
            }
        }
        throw new PatientNotFoundException(
            "Patient with ID " + patientId + " not found!");
    }
    public void displayPatients()
    {
        List<Patient> patients = loadAllPatients();
        if (patients.isEmpty())
        {
            System.out.println("No patient records found.");
            return;
        }
        System.out.println("\n All Patient Records");
        for (Patient p : patients)
        {
            p.displayPatient();
        }
    }
    private boolean patientExists(int patientId)
    {
        List<Patient> patients = loadAllPatients();
        for (Patient p : patients)
        {
            if (p.getPatientId() == patientId)
            {
                return true;
            }
        }
        return false;
    }
    private List<Patient> loadAllPatients()
    {
        List<Patient> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME)))
        {
            String line;
            while ((line = br.readLine()) != null) 
            {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",", 4);
                if (parts.length == 4)
                {
                    int id  = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    int age = Integer.parseInt(parts[2].trim());
                    String disease = parts[3].trim();
                    list.add(new Patient(id, name, age, disease));
                }
            }
        }
        catch (IOException e)
        {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return list;
    }
}