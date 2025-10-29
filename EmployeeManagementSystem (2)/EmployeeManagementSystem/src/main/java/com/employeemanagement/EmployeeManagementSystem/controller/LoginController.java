package com.employeemanagement.EmployeeManagementSystem.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employeemanagement.EmployeeManagementSystem.entities.User;
import com.employeemanagement.EmployeeManagementSystem.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api")
public class LoginController {
	private final UserRepository repo;

	public LoginController(UserRepository repo) {
		super();
		this.repo = repo;
	}
	
	@PostMapping("/login")
	
	public ResponseEntity<?> login(@RequestBody Map<String, String> req,HttpSession session){
		String username=req.get("username");
		String password=req.get("password");
		
		User user = repo.findByUsername(username);
		if(user==null|| !user.getPassword().equals(password)) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Invalid credentials"));
		}
		 // Save to session
        session.setAttribute("username", user.getUsername());
        session.setAttribute("role", user.getRole());

        HttpStatus status;
        switch (user.getRole().toUpperCase()) {
            case "ADMIN": status = HttpStatus.CREATED; break;       // 201
            case "SUPERVISOR": status = HttpStatus.ACCEPTED; break; // 202
            default: status = HttpStatus.OK; break;                 // 200
        }

        return ResponseEntity.status(status).body(Map.of(
                "username", user.getUsername(),
                "role", user.getRole()
        ));
	}
	@PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok(Map.of("message", "Logged out"));
    }

    @GetMapping("/session")
    public ResponseEntity<?> checkSession(HttpSession session) {
        Object username = session.getAttribute("username");
        if (username == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("active", false));
        }
        return ResponseEntity.ok(Map.of(
                "active", true,
                "username", username,
                "role", session.getAttribute("role")
        ));
    }
}
	

