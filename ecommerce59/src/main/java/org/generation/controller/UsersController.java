package org.generation.controller;

import lombok.AllArgsConstructor;
import lombok.experimental.PackagePrivate;
import org.generation.model.Users;
import org.generation.service.UsersService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/users")
@AllArgsConstructor
public class UsersController {
    private final UsersService usersService;

    @GetMapping
    public List<Users> getAllUsers(){
        return usersService.getAllUsers();
    }

    @GetMapping(path="/{userId}")
    public Users getUserById(@PathVariable("userId")Long id){
        return usersService.getUserbyId(id);
    }

    @PutMapping (path = "/{userId}")
    public Users updateUserById(@PathVariable("userId")Long id, @RequestBody Users user){
        return usersService.updateUserById(id, user);
    }

    @DeleteMapping (path = "/{userId}")
    public Users deleteUserById (@PathVariable("userId")Long id){
        return usersService.deleteUserById(id);
    }

}
