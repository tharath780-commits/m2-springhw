package kh.edu.istad.m2testapi.controller;

import kh.edu.istad.m2testapi.dto.UserResponse;
import kh.edu.istad.m2testapi.model.User;
//import kh.edu.istad.m2testapi.repository.UserRepository;
import kh.edu.istad.m2testapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;


import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    @GetMapping("/paging")
    public Page<UserResponse> getAllUserWithPaging(
            @RequestParam(required = false, defaultValue = "0") int pageNumber,
            @RequestParam(required = false, defaultValue = "25") int pageSize
    ){
        return userService.getAllUserWithPaging(pageNumber,pageSize);
    }

    @GetMapping
    public List<UserResponse> getAllUser(){
        return getAllUser();
    }



    @GetMapping("/{id}")
    public UserResponse getByID(@PathVariable UUID id){
        return userService.getByID(id);
    }
    // CREATE user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    // DELETE user
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable UUID id) {

        userService.deleteUser(id);

        return "User deleted successfully";
    }
}
