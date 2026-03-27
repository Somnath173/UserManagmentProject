package com.example.usermanagement.controller;

import com.example.usermanagement.model.User;
import com.example.usermanagement.model.Department;
import com.example.usermanagement.service.DepartmentService;
import com.example.usermanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private DepartmentService departmentService;

    // Add User
    @PostMapping
    public User createUser(@RequestBody Map<String, Object> request) {
        // Extract basic fields
        String username = (String) request.get("username");
        String email = (String) request.get("email");
        String password = (String) request.get("password");

        Department department = null;
        if (request.containsKey("departmentId")) {
            Number deptIdNum = (Number) request.get("departmentId");
            if (deptIdNum != null) {
                department = departmentService.getDepartmentById(deptIdNum.longValue());
            }
        } else if (request.containsKey("department")) {
            // allow passing { "department": { "id": 1 } }
            Object deptObj = request.get("department");
            if (deptObj instanceof Map) {
                Object idObj = ((Map<?, ?>) deptObj).get("id");
                if (idObj instanceof Number) {
                    department = departmentService.getDepartmentById(((Number) idObj).longValue());
                }
            }
        }

        User user = new User(username, email, password, department);

        // roles may be passed as a list of role names
        List<String> roles = null;
        if (request.containsKey("roles")) {
            Object rolesObj = request.get("roles");
            if (rolesObj instanceof List) {
                roles = new ArrayList<>();
                for (Object r : (List<?>) rolesObj) {
                    if (r != null) roles.add(String.valueOf(r));
                }
            }
        }

        if (roles == null) roles = Collections.emptyList();

        return userService.createUser(user, roles);
    }

    // Get User By ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        return userService.getUserById(id);
    }

    // Get All Users with Pagination
    @GetMapping()
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Page<User> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return userService.getAllUsers(pageable);
    }

    // Update User
    @PutMapping("/{id}")
    public User updateUser(@PathVariable int id, @RequestBody Map<String, Object> request) {
        Department department = null;
        if (request.containsKey("departmentId")) {
            Number deptIdNum = (Number) request.get("departmentId");
            if (deptIdNum != null) department = departmentService.getDepartmentById(deptIdNum.longValue());
        } else if (request.containsKey("department")) {
            Object deptObj = request.get("department");
            if (deptObj instanceof Map) {
                Object idObj = ((Map<?, ?>) deptObj).get("id");
                if (idObj instanceof Number) department = departmentService.getDepartmentById(((Number) idObj).longValue());
            }
        }

        User userDetails = new User();
        if (request.containsKey("email")) userDetails.setEmail((String) request.get("email"));
        userDetails.setDepartment(department);

        List<String> roles = null;
        if (request.containsKey("roles")) {
            Object rolesObj = request.get("roles");
            if (rolesObj instanceof List) {
                roles = new ArrayList<>();
                for (Object r : (List<?>) rolesObj) {
                    if (r != null) roles.add(String.valueOf(r));
                }
            }
        }

        return userService.updateUser(id, userDetails, roles);
    }

    // Delete User
    @DeleteMapping("/{id}")
    public Map<String, String> deleteUser(@PathVariable int id) {
        return userService.deleteUser(id);
    }

    // Update deleted to true
    // Fetch user by id, set isDeleted to true, save user, return success message
    // Display the users with isDeleted = false
    @DeleteMapping("/{id}/softDelete")
    public Map<String, String> softDeleteUser(@PathVariable int id) {
        return userService.softDeleteUser(id);
    }

    //Global Exception Handler
    //@ControllerAdvice


    //User not found exception handler
    //@ExceptionHandler(UserNotFoundException.class)

}
