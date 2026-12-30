package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories()
    {
        // get all categories -old
        // return null;


        // retrieve every category from the database - new implementation
        return categoryRepository.findAll();
    }

    public Category getById(int categoryId)
    {
        // get category by id
        // return null;

        // Find the requested category or return null - new implementation
        // if the category does not exist
        return categoryRepository.findById(categoryId)
                .orElse(null);
    }

    public Category create(Category category)
    {
        // create a new category
        category.setCategoryId(0);

        return categoryRepository.save(category);
    }

    public Category update(int categoryId, Category category)
    {
        // update category and return the updated category

        // retrieve the original category
        Category existing = categoryRepository
                .findById(categoryId)
                .orElseThrow();

        // copy the new information
        existing.setName(category.getName());
        existing.setDescription(category.getDescription());

        // save and return the updated category
        return categoryRepository.save(existing);
    }

    public void delete(int categoryId)
    {
        // delete category
        categoryRepository.deleteById(categoryId);

    }
}
