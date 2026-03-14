package com.dheeraj.category.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dheeraj.category.Entity.Category;
import com.dheeraj.category.Exception.CategoryNotFoundException;
import com.dheeraj.category.Repository.CategoryRepository;

@Service
public class CategoryService {
	
	@Autowired
	CategoryRepository catrepo;
	
	public String addcategory(com.dheeraj.category.Entity.Category category) {
		 catrepo.save(category);
		 return null;
		
	}
	
	public List<com.dheeraj.category.Entity.Category> getallCategory(){
		return catrepo.findAll();
		
	}

	public void removecategory(int id) {
		// TODO Auto-generated method stub
		catrepo.deleteById(id);
	}
	
	public Category findCategoryByid(int id) {
		return catrepo.findById(id).orElseThrow(() -> new CategoryNotFoundException("Category not found" + " " + id));
		
	}

}
