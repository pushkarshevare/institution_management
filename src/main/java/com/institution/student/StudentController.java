package com.institution.student;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

	@Autowired
	StudentRepository repo;
	
	
	@PostMapping("/addstudent")
	public StudentAdd addstud(@RequestBody StudentAdd stud)
	{
		return repo.save(stud);
		
	}
	
	@GetMapping("/getstud")
	public List<StudentAdd> getstud()
	{
		return repo.findAll();
	}
	
	@GetMapping("/getstudbyid/{id}")
	public StudentAdd getbyid(@PathVariable int id)
	{
		StudentAdd add = repo.findById(id).get();
		return add;
		
	}
	
	@PutMapping("/update/{id}")
	public StudentAdd update(@RequestBody StudentAdd stud, @PathVariable int id)
	{
		StudentAdd add = repo.findById(id).get();
		add.setName(stud.getName());
		add.setCourse(stud.getCourse());
		return add;
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id)
	{
		repo.deleteById(id);
		return "Done!!!!";
	}

}
