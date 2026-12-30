package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

@Service
public class ProfileService
{
    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository)
    {
        this.profileRepository = profileRepository;
    }

    public Profile create(Profile profile)
    {
        return profileRepository.save(profile);
    }
    // NEW: Retrieve a customer's profile
    public Profile getByUserId(int userId)
    {
        return null;
    }

    // NEW: Update a customer's profile
    public Profile update(int userId, Profile profile)
    {
        return null;
    }
}
