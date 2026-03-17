package task.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import task.entity.Student;
import task.service.StudentService;
@RestController
@RequestMapping("/students")
public class StudentController {
	@Autowired
	private StudentService service;
	
	@PostMapping("/add")
	public Student addStudent(@RequestBody Student student) {
		return service.saveStudent(student);
	}
	@GetMapping("/getAll")
	public List<Student> getAllStudents(){
		return service.getAllStudents();
	}
	
	@GetMapping("/{id}")
	public Student getSingle(@PathVariable Integer id) {
		return service.getStudentById(id);
	}
	
	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable Integer id) {
		return service.deleteStudent(id);
	}

}
