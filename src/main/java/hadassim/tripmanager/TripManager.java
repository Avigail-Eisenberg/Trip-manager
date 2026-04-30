package hadassim.tripmanager;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service;
import java.util.List;
@Service 

public class TripManager {
   
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private TeacherRepository teacherRepository;
    @Autowired  
    private LocationRepository locationRepository;

    public String addTeacher(Teacher newTeacher) {
       if(studentRepository.existsById(newTeacher.getIdNumber()) || 
        teacherRepository.existsById(newTeacher.getIdNumber())) {
        return "ERROR: ID number already exist";}
        teacherRepository.save(newTeacher); 
        return "Teacher added successfully";
    }
    
    
    public String addStudent(Student newStudent) {
        if(studentRepository.existsById(newStudent.getIdNumber()) || 
        teacherRepository.existsById(newStudent.getIdNumber())) {
        return "ERROR: ID number already exist";}
        
        studentRepository.save(newStudent); 
        return "Student added successfully";
    }
    
    public List<Teacher> getAllTeachers() {
      return teacherRepository.findAll();
    }
    public List<Student> getAllStudents() {
      return studentRepository.findAll();
    }

    public Teacher getTeacherById(String searchId) {
        boolean isExist = teacherRepository.existsById(searchId);
        if (isExist) {
            return teacherRepository.findById(searchId).get();
        }
        else{
            throw new Error("Teacher ID does not exist");
        }        
    }

    public Student getStudentById(String searchId) {
        boolean isExist = studentRepository.existsById(searchId);
        if (isExist) {
            return studentRepository.findById(searchId).get();
        }
        else{
            throw new Error("Student ID does not exist");
        }  
    }

    public Student getStudentByIdAndClassNum(String searchId, int classNum) {
        Student student = getStudentById(searchId);
        
        if (student.getClassNum() == classNum) {
            return student;     
        }
        else{
            throw new Error("Student ID does not exist in class " +classNum);
        }
    }

    public List<Student> getAllStudentsInClass(int classNum) {
    return studentRepository.findAllByClassNum(classNum);
    }
    public Location saveLocation(Location location) {
    String idToCheck = location.getID();

        boolean isStudent = studentRepository.existsById(idToCheck);
        boolean isTeacher = teacherRepository.existsById(idToCheck);

        if (isStudent || isTeacher) {
            return locationRepository.save(location);
        } else {
            throw new RuntimeException("Error: ID " + idToCheck + " does not exist in the system (not a student or teacher).");
        }
    }

public List<Location> getAllLocations() {
    return locationRepository.findAll();
}
}
