package com.abhay.blogapp.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhay.blogapp.entities.Category;
import com.abhay.blogapp.exceptions.ResourceNotFoundException;
import com.abhay.blogapp.payloads.CategoryDto;
import com.abhay.blogapp.repositories.CategoryRepo;
import com.abhay.blogapp.services.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService{
	
	@Autowired
	private CategoryRepo categoryRepo;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public CategoryDto createCategory(CategoryDto categoryDto) {
		// TODO Auto-generated method stub
		Category cat=modelMapper.map(categoryDto, Category.class);
		categoryRepo.save(cat);
		return modelMapper.map(cat, CategoryDto.class);
	}

	@Override
	public CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId) {
		// TODO Auto-generated method stub
		Category cat=categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category", "Id", categoryId));
		cat.setCategoryTitle(categoryDto.getCategoryTitle());
		cat.setCategoryDescription(categoryDto.getCategoryDescription());
		Category updatedcategory= categoryRepo.save(cat);
		return modelMapper.map(updatedcategory, CategoryDto.class);
	}

	@Override
	public CategoryDto getCategoryById(Integer categoryId) {
		// TODO Auto-generated method stub
		Category category=categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category", "Id", categoryId));
		return modelMapper.map(category, CategoryDto.class);
	}

	@Override
	public List<CategoryDto> getAllCategories() {
		// TODO Auto-generated method stub
		List<CategoryDto> categoryDtos=categoryRepo.findAll().stream().map(category->modelMapper.map(category, CategoryDto.class)).collect(Collectors.toList());
		return categoryDtos;
	}

	@Override
	public void deleteCategory(Integer categoryId) {
		// TODO Auto-generated method stub
		Category cat=categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category", "Id", categoryId));
		categoryRepo.delete(cat);
	}

	
	/*
	 * public CategoryDto categoryToCategoryDto(Category category) { return
	 * modelMapper.map(category, CategoryDto.class); }
	 * 
	 * public Category categoryDtoToCategory(CategoryDto categoryDto) { return
	 * modelMapper.map(categoryDto, Category.class); }
	 */

}
