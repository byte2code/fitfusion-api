package com.CN.FitFusion.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.CN.FitFusion.dto.UserDto;
import com.CN.FitFusion.exception.UserNotFoundException;
import com.CN.FitFusion.model.Diet;
import com.CN.FitFusion.model.Exercise;
import com.CN.FitFusion.model.Role;
import com.CN.FitFusion.model.User;
import com.CN.FitFusion.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() ->
                new UserNotFoundException("User not found with ID: " + id));
    }

    @Transactional
    public User registerUser(UserDto userDto) {
        User user = User.builder()
                .email(userDto.getEmail())
                .password(passwordEncoder.encode(userDto.getPassword()))
                .age(userDto.getAge())
                .gender(userDto.getGender())
                .contactNo(userDto.getContactNo())
                .build();
        
        String userType = userDto.getUserType();
        if (userType == null) userType = "CUSTOMER"; // default if null

        // Assign roles by userType string
        Set<Role> roles = new HashSet<>();
        Role role = new Role();
        switch (userType.toUpperCase()) {
        case "ADMIN": role.setRoleName("ROLE_ADMIN"); break;
        case "TRAINER": role.setRoleName("ROLE_TRAINER"); break;
        default: role.setRoleName("ROLE_CUSTOMER");
        }
        roles.add(role);
        user.setRoles(roles);

        return userRepository.save(user);
    }

    @Transactional
    public User updateUser(Long id, UserDto userDto) {
        User existingUser = getUserById(id);
        existingUser.setEmail(userDto.getEmail());
        existingUser.setAge(userDto.getAge());
        existingUser.setGender(userDto.getGender());
        existingUser.setContactNo(userDto.getContactNo());

        if (userDto.getPassword() != null && !userDto.getPassword().isBlank()) {
            existingUser.setPassword(passwordEncoder.encode(userDto.getPassword()));
        }

        // Update roles similarly if desired...

        return userRepository.save(existingUser);
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }

    public List<Exercise> getUserExercises(Long userId) {
        User user = getUserById(userId);
        return user.getExerciseList();
    }

    public List<Diet> getUserDiets(Long userId) {
        User user = getUserById(userId);
        return user.getDiets();
    }
}
