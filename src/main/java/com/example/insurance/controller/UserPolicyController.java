package com.example.insurance.controller;

import com.example.insurance.entity.UserPolicy;
import com.example.insurance.service.UserPolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/userpolicies")
public class UserPolicyController {

    @Autowired
    private UserPolicyService service;

    // ✅ CREATE
    @PostMapping
    public UserPolicy create(@RequestBody UserPolicy userPolicy) {
        return service.create(userPolicy);
    }

    // ✅ GET ALL
    @GetMapping
    public List<UserPolicy> getAll() {
        return service.getAll();
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "Deleted successfully";
    }
}