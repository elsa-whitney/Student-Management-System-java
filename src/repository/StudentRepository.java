package repository;
//student repository handles data storage using collections. it does not contain GUI or any business logic
import model.Student;
import java.util.*;

public class StudentRepository {
     //data structure
    private final List<Student> studentList;
    private final Set<String> studentIds;
    private final Map<String, Student> studentMap;

    //constructor
    public StudentRepository() {
        studentList = new ArrayList<>();
        studentIds = new HashSet<>();
        studentMap = new HashMap<>();
    }
//add students
    public boolean addStudent(Student student) {
        //check for duplicate using set
        if (studentIds.contains(student.getID())) {
            return false;
        }

        //Add to all collections
        studentList.add(student);
        studentIds.add(student.getID());
        studentMap.put(student.getID(), student);

        return true;
    }
        //removes a student by Id

        public boolean removeStudent(String id) {
            //check if student exist
            if(!studentIds.contains(id)) {
                return false;
            }
            Student student = studentMap.get(id);

            studentList.remove(student);
            studentIds.remove(id);
            studentMap.remove(id);
            return true;
        }
        //find a student by ID

        public Student findStudentById(String id) {
            return studentMap.get(id);
        }
        //returns all students

        public List<Student> getAllStudents() {
             return new ArrayList<>(studentList);
        }
        //update an existing student

        public boolean updateStudent(Student updateStudent) {
             String id = updateStudent.getID();
             if (!studentIds.contains(id)) {
                 return false;
             }
             Student existingStudent=studentMap.get(id);

             //update fields
            existingStudent.setNAME(updateStudent.getNAME());
            existingStudent.setAGE(updateStudent.getAGE());
        existingStudent.setCOURSE(updateStudent.getCOURSE());
        existingStudent.setMARKS(updateStudent.getMARKS());
        return true;
             }
        }




