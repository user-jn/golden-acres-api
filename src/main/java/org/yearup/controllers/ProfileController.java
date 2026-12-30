package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/profile")
@CrossOrigin
@PreAuthorize("isAuthenticated()")

public class ProfileController {
    private final ProfileService profileService;
    private final UserService userService;

    // constructor dependency injection

    public ProfileController(ProfileService profileService,
                             UserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }


        @GetMapping
        public Profile getProfile(Principal principal) {
            // get the currently logged in username
            String userName = principal.getName();

            // retrieve the corresponding database user
            User user = userService.getByUserName(userName);
            int userId = user.getId();

            // retrieve the customer's profile
            Profile profile = profileService.getByUserId(userId);

            // check whether the profile exist
            if (profile == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND);
            }

            return profile;
        }


            @PutMapping
            public Profile updateProfile(@RequestBody Profile profile,
                Principal principal)
            {
                // get the currently logged-in username
                String userName = principal.getName();

                // retrieve the customer from the database
                User user = userService.getByUserName(userName);
                int userId = user.getId();

                // update the current customer's profile
                Profile updated = profileService.update(userId, profile);

                // check whether the profile exists
                if (updated == null)
                {
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND);
                }

                return updated;

            }
        }