package com.dheeraj.category.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dheeraj.category.Entity.Category;
import com.dheeraj.category.Service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/category")
public class CategoryController {
	
	@Autowired
	CategoryService catservice;
	
	@PostMapping("/createcategory")
	public String CreateCategory(@Valid @RequestBody Category category) {
	return 	catservice.addcategory(category);
	
	}
	
	@GetMapping("/viewcategory")
	public List<Category> viewcategory() {
		return catservice.getallCategory();
	}
	
	@DeleteMapping("{id}")
	public void deleteCategory(@PathVariable int id) {
		catservice.removecategory(id);
	}

	@GetMapping("{id}")
	public Category getCategoryByid(@PathVariable int id) {
		return catservice.findCategoryByid(id);
		
	}
	
}
