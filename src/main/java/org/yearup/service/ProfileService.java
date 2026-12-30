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
        // retrieve the customer's profile
        return profileRepository.findById(userId)
                .orElse(null);    }

    // NEW: Update a customer's profile
    public Profile update(int userId, Profile profile) {
        // retrieve the existing customer's profile
        Profile existing = profileRepository.findById(userId)
                .orElse(null);

        // check whether the profile exists
        if (existing == null) {
            return null;
        }
        // update the customer's personal information
        existing.setFirstName(profile.getFirstName());
        existing.setLastName(profile.getLastName());
        existing.setPhone(profile.getPhone());
        existing.setEmail(profile.getEmail());
        existing.setAddress(profile.getAddress());
        existing.setCity(profile.getCity());
        existing.setState(profile.getState());
        existing.setZip(profile.getZip());

        // save and return the updated profile
        return profileRepository.save(existing);
    }

}
