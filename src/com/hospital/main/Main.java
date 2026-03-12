package com.hospital.main;

import com.hospital.exception.DuplicatePatientException;
import com.hospital.exception.InvalidAgeException;
import com.hospital.exception.PatientNotFoundException;
import com.hospital.patient.Patient;
import com.hospital.service.HospitalService;
import java.util.Scanner;

public class Main {
    private static HospitalService service = new HospitalService();
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) 
    {
        int choice;
        do {
            printMenu();
            System.out.print("Enter your choice:");
            choice = readInt();
            switch (choice) 
            {
                case 1 -> addPatient();
                case 2 -> displayPatients();
                case 3 -> searchPatient();
                case 4 -> System.out.println("Exiting system.bye!");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);
    }
    private static void printMenu()
    {
        System.out.println("\n Hospital Patient Record System ");
        System.out.println("1. Add Patient");
        System.out.println("2. Display All Patients");
        System.out.println("3. Search Patient by ID");
        System.out.println("4. Exit");
    }
    private static void addPatient()
    {
        try {
            System.out.print("Enter Patient ID: ");
            int id = readInt();
            System.out.print("Enter Patient Name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Enter Age: ");
            int age = readInt();
            validateAge(age);
            System.out.print("Enter Disease: ");
            String disease = scanner.nextLine().trim();
            Patient patient = new Patient(id, name, age, disease);
            service.addPatient(patient);
        } catch (InvalidAgeException e)
        {
            System.out.println("Invalid Age Error: " + e.getMessage());
        } 
        catch (DuplicatePatientException e)
        {
            System.out.println("Duplicate Patient Error: " + e.getMessage());
        }
    }
    private static void displayPatients() {
        service.displayPatients();
    }
    private static void searchPatient() {
        try {
            System.out.print("Enter Patient ID to search: ");
            int id = readInt();
            Patient found = service.searchPatient(id);
            System.out.println("\n--- Patient Found ---");
            found.displayPatient();
        }
        catch (PatientNotFoundException e) 
        {
            System.out.println("Search Error: " + e.getMessage());
        }
    }
    private static void validateAge(int age) throws InvalidAgeException 
    {
        if (age < 0 || age > 120) 
        {
            throw new InvalidAgeException(
                "Age must be between 0 and 120. Provided: " + age);
        }
    }
    private static int readInt()
    {
        int value = -1;
        try
        {
            value = Integer.parseInt(scanner.nextLine().trim());
        } 
        catch (NumberFormatException e) 
        {
            System.out.println("Invalid number input.");
        }
        return value;
    }
}