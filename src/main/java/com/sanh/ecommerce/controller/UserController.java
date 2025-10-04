package com.sanh.ecommerce.controller;


import com.sanh.ecommerce.dto.request.LoginRequest;
import com.sanh.ecommerce.dto.request.SignupRequest;

import com.sanh.ecommerce.models.User;

import com.sanh.ecommerce.service.UserService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*", maxAge = 3600)

public class UserController {
    private final UserService userService;
   

    public UserController(UserService userService) {
        this.userService = userService;
        
        
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@Valid @RequestBody LoginRequest loginRequest) {
        return userService.userLogin(loginRequest);
    }
    
    @PostMapping("/register")
    public ResponseEntity<?> signUpUser(@Valid @RequestBody SignupRequest signupRequest) {
        return userService.userRegister(signupRequest);
    }
    
    @PostMapping("/logout")
    public ResponseEntity<?> userLogout() {
        return userService.userLogout();
    }

    @GetMapping("/all")
    //@PreAuthorize("hasRole('ADMIN')")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @Valid @RequestBody User user) {
        return userService.updateUser(id, user);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {
        return userService.deleteUser(id);
    }


//    @PostMapping("api/login")
//    public ResponseEntity<?>loginUser(@Valid  @RequestBody LoginRequest loginRequest){
//        //get data of user for authentication and check username and password
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
//
//        SecurityContextHolder.getContext().setAuthentication(authentication);//set authentication to security context
//        String jwt = jwtUtils.generateToken(authentication);//generate jwt token
//
//        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
//        Set<String>roles = userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toSet());
//
//        return ResponseEntity.ok(new JwtResponse(jwt,
//                userDetails.getId(),
//                userDetails.getUsername(),
//                userDetails.getEmail(),
//                roles));
//    }

}
