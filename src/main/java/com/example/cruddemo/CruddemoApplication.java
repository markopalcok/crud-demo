package com.example.cruddemo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.cruddemo.dao.StudentDAO;
import com.example.cruddemo.entity.Student;

@SpringBootApplication
public class CruddemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CruddemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(final StudentDAO studentDAO) {
        return runner -> {
            //this.createStudent(studentDAO);

            //this.createMultipleStudents(studentDAO);

            readStudent(studentDAO);

        };
    }

    private void readStudent(final StudentDAO studentDAO) {

        System.out.println("Creating a new student object...");
        Student tempStudent = new Student("Stevica", "Stevo", "stevo.stevica@stevica");

        System.out.println("Saving...");
        studentDAO.save(tempStudent);

        int theId = tempStudent.getId();
        System.out.println("Saved student. Generated id: " + theId);
        Student myStudent = studentDAO.findById(theId);

        System.out.println("Found the student: " + myStudent.getId() + " " + myStudent.getFirstName());

    }

    private void createMultipleStudents(final StudentDAO studentDAO) {

        System.out.println("Creating 3 student objects");
        final Student tempStudent = new Student("Mirko", "Mirkovic", "mirko@mirko.mirko");
        final Student tempStudent2 = new Student("Duro", "Durovic", "duro@mirko.hr");
        final Student tempStudent3 = new Student("Pero", "Peric", "pero@mirko.com");

        System.out.println("Saving student...");
        studentDAO.save(tempStudent);
        studentDAO.save(tempStudent2);
        studentDAO.save(tempStudent3);

        System.out.println("Saved student. Generated id: " + tempStudent.getId());
        System.out.println("Saved student. Generated id: " + tempStudent2.getId());
        System.out.println("Saved student. Generated id: " + tempStudent3.getId());

    }

    private void createStudent(StudentDAO studentDAO) {
        System.out.println("Creating a new student object");
        final Student tempStudent = new Student("Mirko", "Mirkovic", "mirko@mirko.mirko");

        System.out.println("Saving student...");
        studentDAO.save(tempStudent);

        System.out.println("Saved student. Generated id: " + tempStudent.getId());

    }

}
