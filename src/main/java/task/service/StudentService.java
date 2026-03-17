package task.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import task.entity.Student;
import task.repository.StudentRepository;
@Service
public class StudentService {
	@Autowired
	private StudentRepository repo;
	
	public Student saveStudent(Student student) {
		return repo.save(student);
	}
	public List<Student>getAllStudents()
	{
		return repo.findAll();
	}

	public Student getStudentById(Integer id) {
		return repo.findById(id).orElse(null);
	}
	
	public String deleteStudent(Integer id) {
		repo.deleteById(id);
		return "delete sucessfully";
	}
}
