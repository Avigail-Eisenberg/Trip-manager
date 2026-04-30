package hadassim.tripmanager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController 
@RequestMapping("/api")
@CrossOrigin(origins = "*")


public class TripController {
    
    @Autowired
    private TripManager tripManager;
    @PostMapping("/addTeacher")
    public String addTeacher(@RequestBody Teacher teacher) {  
        return tripManager.addTeacher(teacher);
    }

    @PostMapping("/addStudent")
    public String addStudent(@RequestBody Student student) {
        return tripManager.addStudent(student);
    }

    @GetMapping("/allTeachers")
    public List<Teacher> getAllTeachers() {
        return tripManager.getAllTeachers();
    }
    
    @GetMapping("/allStudents")
    public List<Student> getAllStudents() {
        return tripManager.getAllStudents();
    }

    
    @GetMapping("/class/{classNum}")
    public List<Student> getStudentsByClass(@PathVariable int classNum) {
        return tripManager.getAllStudentsInClass(classNum);
    }

    @PostMapping("/login")
    public Teacher login(@RequestBody String searchId) {
       try { Teacher curr = tripManager.getTeacherById(searchId);
                System.out.println( "Login successfully, hello" + curr.getFirstName());  
                return curr; 
        }
        catch (Error e) {
            System.out.println(e.getMessage());
            return null;
        }
    } 

@Autowired
private LocationRepository locationRepository;

@PostMapping("/updateLocation")
public String updateLocation(@RequestBody Location request) {
    try {
        tripManager.saveLocation(request);
        return "Location updated successfully";
        
    } catch (Exception e) {
        System.out.println("Error saving location: " + e.getMessage());
        return ("Error saving location: " + e.getMessage()) ;
    }
}

@GetMapping("/allLocations")
public List<Location> getAllLocations() {
    return locationRepository.findAll();
}    
}
 



