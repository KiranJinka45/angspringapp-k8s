package com.AngSpringCrudEmpApp.employeeController;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AngSpringCrudEmpApp.employeeRepository.EmployeeRepository;
import com.AngSpringCrudEmpApp.entity.Employee;
import com.AngSpringCrudEmpApp.exception.ResourceNotFoundException;

@RestController
//@CrossOrigin(origins = {"http://localhost:4200"})
@RequestMapping("/api")
public class EmployeeController {
	
	@Autowired
	private EmployeeRepository repository;
	
	@GetMapping("/getEmployees")
	public List<Employee> getAllEmployees() {
		return repository.findAll();
	}
	@PostMapping("/addEmployee")
	public Employee createEmployee(@RequestBody Employee employee) {
		return  repository.save(employee);
	}
	
	@GetMapping("/employees/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
		Employee employee = repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not exists with this id :"+ id));
		return ResponseEntity.ok(employee);
		
	}
	
	@PutMapping("/employees/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employeeDetails) {
		
		Employee employee = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not exists with this id :"+ id));
		 employee.setFirstname(employeeDetails.getFirstname());
		 employee.setLastname(employeeDetails.getLastname());
		 employee.setEmail(employeeDetails.getEmail());
		
		return ResponseEntity.ok(employee);
		
	}
	@DeleteMapping("/employees/{id}")
	public ResponseEntity<Map<String, Boolean>> deleteEmployee (@PathVariable Long id) {
		
		Employee employee = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("employeenot exists with id : " + id));
		repository.delete(employee);
		Map<String, Boolean> res = new HashMap<>();
		res.put("deleted",Boolean.TRUE );
		
		return ResponseEntity.ok(res);
	}
	

}
