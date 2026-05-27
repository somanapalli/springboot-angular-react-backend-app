package com.ibm.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.entity.User;
import com.ibm.repository.UserRepository;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repo;

    // INSERT

    @PostMapping
    public User addUser( @Valid  @RequestBody User user) {

        return repo.save(user);
    }

    // GET ALL

    @GetMapping
    public List<User> getUsers() {

        return repo.findAll();
    }

    // GET BY ID

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {

        return repo.findById(id).orElse(null);
    }

    // UPDATE

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,
    		@Valid  @RequestBody  User user) {

        user.setId(id);

        return repo.save(user);
    }

    // DELETE

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {

        repo.deleteById(id);
    }

}