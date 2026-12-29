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
    void getAllCategories_shouldReturnAllCategories()
    {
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
    void getById_shouldReturnNullWhenCategoryDoesNotExist()
    {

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
}
