package com.example.Playlist.User;

import org.springframework.beans.factory.annotation.Autowire;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")  
public class UserController {

    @Autowired
    private UserService userService;  

    @PostMapping("/create")
    public User createUser(@RequestBody UserDTO userDTO) {  
        return userService.createUser(userDTO);
    }

    @GetMapping("/get/{id}")
    public User getUserById(@PathVariable Long id) {  
        return userService.getUserById(id);
    }

    @PutMapping("/update/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO) {  
        return userService.updateUser(id, userDTO);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable Long id) {  
        userService.deleteUser(id);
    }
}
