package service;
import model.Student;
import repository.StudentRepository;

import java.util.List;

public class StudentService {
    private final StudentRepository repository;

    //constructor
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }
        public String addStudent(String id, String Name, int age, String course, double marks) {

            //vallidation
            if (id== null|| id.isEmpty()) {
                return "ID cannot be empty";
            }

            if (Name == null || Name.isEmpty()){
                return "Name cannot be empty";
            }
            if (age<=0) {
                return "Age must be greater than 0";
            }
            if (marks<0 || marks>100) {
                return "Marks must be between 0 and 100" ;

            }
            //create student object

            Student student = new Student(id,Name,age,marks, course);

            //save to repository

            boolean added = repository.addStudent(student);

            if (!added) {
                 return "Student exist";

            }
            return "student added successfully";
        }

        //remove student

        public String removeStudent(String id)
        {
            if(id==null || id.isEmpty()) {
                return "ID cannot be empty";
            }
            boolean removed =repository.removeStudent(id);

            if(!removed) {
                return "Student not found";
            }
            return "Student removed successfully";
        }
        //search student

        public Student findStudent(String id){
            if(id==null || id.isEmpty()) {
                return null;
            }
            return repository.findStudentById(id);
        }

        //get all student

        public List<Student> getAllStudents(){
            return repository.getAllStudents();
        }
        //update student

        public String updateStudent(String id, String name, int age, double marks, String course) {
        Student studentToUpdate = new Student(id, name, age, marks, course);
            boolean update = repository.updateStudent(studentToUpdate);

        if(!update) {
            return "Student not found";
        }
        return "student updated successfully";
    }
}
