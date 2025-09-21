package com.example.demo.controller;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.Dummytasks;
import com.example.demo.repository.Dummyrep;

@RequestMapping("postmethod")
@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class Sample {
	
	//Dependency injection
	@Autowired
	private Dummyrep Intobj;

	//post method
	@PostMapping
	public Dummytasks postmethod(@RequestBody Dummytasks obj) {
		
		return Intobj.save(obj);
	}
	@GetMapping
	public List<Dummytasks> getAllTasks() {
		
		return Intobj.findAll();
	}
	@PutMapping("/{id}")
	public Dummytasks updateTaks(@PathVariable Long id,@RequestBody Dummytasks obj){
		System.out.println(obj.getDescription());
		obj.setId(id); 
		return Intobj.save(obj);
		
	}
	
}
