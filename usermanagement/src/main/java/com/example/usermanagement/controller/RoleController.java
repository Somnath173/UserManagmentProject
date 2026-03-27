package com.example.usermanagement.controller;

import com.example.usermanagement.model.Role;
import com.example.usermanagement.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    // Create Role
    @PostMapping
    public Role createRole(@RequestBody Role role) {
        return roleService.createRole(role);
    }

    // Get Role By ID
    @GetMapping("/{id}")
    public Role getRoleById(@PathVariable Long id) {
        return roleService.getRoleById(id);
    }

    // Get All Roles
    @GetMapping
    public List<Role> getAllRoles() {
        return roleService.getAllRoles();
    }

    // Update Role
    @PutMapping("/{id}")
    public Role updateRole(
            @PathVariable Long id,
            @RequestBody Role roleDetails) {
        return roleService.updateRole(id, roleDetails);
    }

    // Delete Role
    @DeleteMapping("/{id}")
    public Map<String, String> deleteRole(@PathVariable Long id) {
        roleService.deleteRole(id);
        Map<String, String> response = new java.util.HashMap<>();
        response.put("message", "Role deleted successfully");
        return response;
    }
}
