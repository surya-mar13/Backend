package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
public class SearchController {

    @Autowired
    UserRepository userRepo;

    @GetMapping("/search")
    public List<Users> searchUsers(@RequestParam(required = false) Long id, @RequestParam(required = false) String email) {
        if (id != null) {
            Optional<Users> user = this.userRepo.findById(id);
            return user.isPresent() ? Collections.singletonList(user.get()) : Collections.emptyList();
        } else if (email != null && !email.isEmpty()) {
            Users u = this.userRepo.findByEmail(email);
            return u != null ? Collections.singletonList(u) : Collections.emptyList();
        }
        return this.userRepo.findAll();
    }
}
