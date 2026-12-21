package com.taskflow.taskflow_api.controller;

import com.taskflow.taskflow_api.dto.request.ChangePasswordRequest;
import com.taskflow.taskflow_api.dto.request.UpdateProfileRequest;
import com.taskflow.taskflow_api.dto.response.UserResponse;
import com.taskflow.taskflow_api.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable Long id){
        return userService.getById(id);
    }
    @GetMapping
    public List<UserResponse>findAll(){
        return userService.findAll();
    }

    //update
    @PutMapping("/{id}")
    public UserResponse updateProfile(@PathVariable Long id,@Valid @RequestBody UpdateProfileRequest req){
        return userService.updateProfile(id,req);
    }
    @PutMapping("/{id}/password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updatePassword(@PathVariable Long id, @Valid@RequestBody ChangePasswordRequest req){
        userService.changePassword(id,req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivate(@PathVariable Long id){
        userService.deactive(id);
    }
}
