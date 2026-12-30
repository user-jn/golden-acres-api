package org.yearup.service;


import org.junit.jupiter.api.Test;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class ProfileServiceTest {
    @Test
    void getByUserId_shouldReturnCorrectProfile()
    {
        // arrange
        ProfileRepository repository =
                mock(ProfileRepository.class);

        ProfileService service =
                new ProfileService(repository);

        Profile profile = new Profile();
        profile.setUserId(4);
        profile.setFirstName("Test");
        profile.setLastName("User");

        when(repository.findById(4))
                .thenReturn(Optional.of(profile));

        // act
        Profile actual = service.getByUserId(4);

        // assert
        assertNotNull(actual);
        assertEquals(4, actual.getUserId());
        assertEquals("Test", actual.getFirstName());
        assertEquals("User", actual.getLastName());

    }
    @Test
    void getByUserId_shouldReturnNullWhenProfileDoesNotExist()
    {
         // arrange
        ProfileRepository repository =
                mock(ProfileRepository.class);

        ProfileService service =
                new ProfileService(repository);

        when(repository.findById(9999))
                .thenReturn(Optional.empty());

        // act
        Profile actual = service.getByUserId(9999);

        // assert
        assertNull(actual);
        verify(repository).findById(9999);
    }
    @Test
    void update_shouldSaveProfileInformation()
    {
        //arrange
        ProfileRepository repository =
                mock(ProfileRepository.class);

        ProfileService service =
                new ProfileService(repository);


        // existing customer's profile
        Profile existing = new Profile();
        existing.setUserId(4);

        // new information submitted by the customer
        Profile updated = new Profile(
                9999,
                "Test",
                "User",
                "555-123-4567",
                "testuser@example.com",
                "123 Test Street",
                "Test City",
                "TX",
                "12345"
        );

        when(repository.findById(4))
                .thenReturn(Optional.of(existing));

        when(repository.save(existing))
                .thenReturn(existing);


        // act
        Profile actual = service.update(4, updated);


        // assert
        assertNotNull(actual);
        assertEquals(4, actual.getUserId());
        assertEquals("Test", actual.getFirstName());
        assertEquals("User", actual.getLastName());
        assertEquals("555-123-4567", actual.getPhone());
        assertEquals("testuser@example.com", actual.getEmail());
        assertEquals("123 Test Street", actual.getAddress());
        assertEquals("Test City", actual.getCity());
        assertEquals("TX", actual.getState());
        assertEquals("12345", actual.getZip());

        verify(repository).save(existing);
    }

    @Test
    void update_shouldRejectNonexistentProfile()
    {
         // arrange
        ProfileRepository repository =
                mock(ProfileRepository.class);

        ProfileService service =
                new ProfileService(repository);

        when(repository.findById(9999))
                .thenReturn(Optional.empty());

        // act
        Profile actual = service.update(9999, new Profile());

        // assert
        assertNull(actual);

        verify(repository).findById(9999);
        verify(repository, never()).save(any(Profile.class));

    }
}
