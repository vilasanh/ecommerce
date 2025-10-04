package com.sanh.ecommerce.service;

import com.sanh.ecommerce.dto.request.LoginRequest;
import com.sanh.ecommerce.dto.request.SignupRequest;
import com.sanh.ecommerce.dto.response.JwtResponse;

import com.sanh.ecommerce.models.User;
import com.sanh.ecommerce.repositories.UserRepository;
import com.sanh.ecommerce.utils.JwtUtils;
import com.sanh.ecommerce.utils.UserDetailsImpl;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;
    private final Logger logger = LoggerFactory.getLogger(UserService.class);


    public UserService(UserRepository userRepository, AuthenticationManager authenticationManager, JwtUtils jwtUtils, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
        this.passwordEncoder = passwordEncoder;
    }

    public ResponseEntity<?> userLogin(LoginRequest loginRequest) {
        //check username and password is correct
        logger.info("usernameFromRequest: {}", loginRequest.getUsername(), " passwordFromRequest: {}", loginRequest.getPassword());

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateToken(authentication);
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        Set<String> roles = userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toSet());
        return ResponseEntity.ok(new JwtResponse(jwt,
                userDetails.getId(),
                userDetails.getUsername(),
                userDetails.getEmail(),
                roles));
    }

    public ResponseEntity<?> userRegister(SignupRequest signupRequest)  {
        if (userRepository.existsByUsername(signupRequest.getUsername())) {
            return ResponseEntity.badRequest().body("already.exists");
        }
        if (userRepository.existsByEmail(signupRequest.getEmail())) {
            return ResponseEntity.badRequest().body("email.already.exists");
        }
        User user = new User();
        user.setUsername(signupRequest.getUsername());
        user.setEmail(signupRequest.getEmail());
        user.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
        user.setCreatedAt(LocalDateTime.now());


        Set<String> roles = new HashSet<>();

        if (signupRequest.getRole() == null || signupRequest.getRole().isEmpty() || (signupRequest.getRole().contains("") && signupRequest.getRole().size() == 1)) {
            roles.add("USER");
        } else {
            signupRequest.getRole().forEach(role -> {
                switch (role) {
                    case "ADMIN":
                        roles.add("ADMIN");
                        break;
                    case "USER":
                        roles.add("USER");
                        break;
                }
            });
        }
        user.setRoles(roles);
        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully");

    }

    public ResponseEntity<?> userLogout() {
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok("User logged out successfully");
    }

    public User getUserById(String id) {
        return userRepository.findById(id).orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    @Transactional
    public ResponseEntity<?> updateUser(String id, User user) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        existingUser.setUsername(user.getUsername());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(user.getPassword());
        existingUser.setRoles(user.getRoles());
            existingUser.updateDetails(user);//test event
        userRepository.save(existingUser);

        return ResponseEntity.ok("User updated successfully");
    }
    public ResponseEntity<?> deleteUser(String id) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        userRepository.delete(existingUser);
        return ResponseEntity.ok("User deleted successfully");
    }
}
