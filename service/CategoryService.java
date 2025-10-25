package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepoository;

@Service
public class CategoryService {

	private final CategoryRepoository repo;

	public CategoryService(CategoryRepoository repo) {
		this.repo = repo;
	}

	public List<Category> getAllCategories() {
		return repo.findAll();
	}

	public Optional<Category> getCategoryById(Long id) {
		return repo.findById(id);
	}

	public Category saveCategory(Category category) {
		return repo.save(category);
	}

	public Category updateCategory(Long id, Category updatedCategory) {
		return repo.findById(id).map(existing -> {
			existing.setTitle(updatedCategory.getTitle());
			existing.setImage(updatedCategory.getImage());
			existing.setSlug(updatedCategory.getSlug());
			return repo.save(existing);
		}).orElseThrow(() -> new RuntimeException("Category not found"));
	}

	public void deleteCategory(Long id) {
		repo.deleteById(id);
	}
}