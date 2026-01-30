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
public class EmployeeController {

	
	@Autowired
	EmployeeRepository repo;
	
	@PostMapping("/createmp")
	public EmployeeAdd createmp(@RequestBody EmployeeAdd emp)
	{
		return repo.save(emp);
	}
	
	@GetMapping("/getemp")
	public List<EmployeeAdd> getemp()
	{
		 return repo.findAll();
	}
	
	@GetMapping("/getemp/{id}")
	public EmployeeAdd getbyid(@PathVariable int id)
	{
		EmployeeAdd add = repo.findById(id).get();
		return add;
		
	}
	
	@PutMapping("/updatemp/{id}")
	public EmployeeAdd update(@RequestBody EmployeeAdd emp,@PathVariable int id)
	{
		EmployeeAdd add = repo.findById(id).get();
		add.setName(emp.getName());
		add.setSubject(emp.getSubject());
		return add;
		
	}
	
	@DeleteMapping("deletemp/{id}")
	public String deletemp(@PathVariable int id)
	{
		repo.deleteById(id);
		return "Done!!!!";
	}
}
