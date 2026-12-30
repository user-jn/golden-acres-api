package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CategoryServiceTest {
    @Test
    void getAllCategories_shouldReturnAllCategories() {
        // arrange: create mock repository
        CategoryRepository repository =
                mock(CategoryRepository.class);

        CategoryService service =
                new CategoryService(repository);

        // create sample categories

        Category produce =
                new Category(1, "Fresh Produce", "Fresh fruits and vegetables");

        Category dairy =
                new Category(2, "Dairy & Eggs", "Fresh dairy products");

        // simulate the database returning two categories
        when(repository.findAll())
                .thenReturn(List.of(produce, dairy));

        // act: call the service method
        List<Category> actual = service.getAllCategories();


        // assert: verify both categories were returned

        assertNotNull(actual);
        assertEquals(2, actual.size());

        verify(repository).findAll();

    }

    @Test
    void getById_shouldReturnCorrectCategory() {
        // arrange
        CategoryRepository repository =
                mock(CategoryRepository.class);

        CategoryService service =
                new CategoryService(repository);

        Category produce =
                new Category(1, "Fresh Produce", "Fresh fruits and vegetables");

        when(repository.findById(1))
                .thenReturn(Optional.of(produce));

        // act
        Category actual = service.getById(1);

        // assert
        assertNotNull(actual);
        assertEquals(1, actual.getCategoryId());
        assertEquals("Fresh Produce", actual.getName());
    }

    @Test
    void getById_shouldReturnNullWhenCategoryDoesNotExist() {

        // arrange
        CategoryRepository repository =
                mock(CategoryRepository.class);

        CategoryService service =
                new CategoryService(repository);

        when(repository.findById(9999))
                .thenReturn(Optional.empty());

        // act
        Category actual = service.getById(9999);

        // assert
        assertNull(actual);
        verify(repository).findById(9999);
    }

    @Test
    void create_shouldSaveNewCategory() {
        // arrange
        CategoryRepository repository =
                mock(CategoryRepository.class);

        CategoryService service =
                new CategoryService(repository);

        // new category submitted by the administrator
        Category category =
                new Category(0, "Local Honey", "Locally produced honey");

        // simulate the database assigning an ID

        Category saved =
                new Category(4, "Local Honey", "Locally produced honey");

        when(repository.save(category)).thenReturn(saved);

        // act
        Category actual = service.create(category);


        // assert
        assertNotNull(actual);
        assertEquals(4, actual.getCategoryId());
        assertEquals("Local Honey", actual.getName());

        verify(repository).save(category);
    }

    @Test
    void update_shouldSaveUpdatedCategory()
    {

        // arrange
        CategoryRepository repository =
                mock(CategoryRepository.class);

        CategoryService service =
                new CategoryService(repository);

        // original category
        Category existing =
                new Category(4, "Local Honey", "Fresh honey");

        // new information submitted by the administrator
        Category updated =
                new Category(0, "Organic Honey", "Locally sourced organic honey");

        when(repository.findById(4))
                .thenReturn(Optional.of(existing));

        when(repository.save(existing))
                .thenReturn(existing);

        // act
        Category actual = service.update(4, updated);

        // assert
        assertNotNull(actual);
        assertEquals(4, actual.getCategoryId());
        assertEquals("Organic Honey", actual.getName());
        assertEquals("Locally sourced organic honey",
                actual.getDescription());

        verify(repository).save(existing);
    }


    @Test
    void delete_shouldRemoveCategory()
    {
        // arrange
        CategoryRepository repository =
                mock(CategoryRepository.class);

        CategoryService service =
                new CategoryService(repository);


        // act
        service.delete(4);

        // assert
        verify(repository).deleteById(4);

    }
 }

