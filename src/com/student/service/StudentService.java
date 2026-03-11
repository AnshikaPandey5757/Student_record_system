package com.student.service;

import com.student.model.Student;
import com.student.util.InvalidMarksException;

import java.io.*;

public class StudentService {

    private static final String FILE_NAME = "students.txt";

    public void addStudent(Student s) throws InvalidMarksException {

        if (s.getMarks() > 100 || s.getMarks() < 0) {
            throw new InvalidMarksException("Marks must be between 0 and 100");
        }

        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            fw.write(s.toString() + "\n");
            fw.close();

            System.out.println("Student added successfully");

        } catch (FileNotFoundException e) {
            System.out.println("File not found");

        } catch (IOException e) {
            System.out.println("Error writing to file");
        }
    }

    public void displayStudents() {

        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));

            String line;

            System.out.println("\nStudent Records:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found");

        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}