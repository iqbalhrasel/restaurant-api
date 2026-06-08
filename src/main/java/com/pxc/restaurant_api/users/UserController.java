package com.pxc.restaurant_api.users;

import com.pxc.restaurant_api.commons.ErrorDto;
import com.pxc.restaurant_api.users.dtos.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    @GetMapping("/details")
    public ResponseEntity<UserDto> getDetails(){
        UserDto dto = userService.getDetails();
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/admin")
    public ResponseEntity<List<UserStaffDto>> getStaffs(){
        List<UserStaffDto> dtos = userService.getStaffs();
        return ResponseEntity.ok(dtos);
    }

    @PostMapping("/admin")
    public ResponseEntity<UserStaffDto> createStaff(@Valid @RequestBody UserStaffRegisterRequest request){
        UserStaffDto dto = userService.createStaff(request);
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/admin/{id}")
    public ResponseEntity<Void> updateStaffName(@PathVariable(name = "id") Long id,
                                                        @Valid @RequestBody UserStaffNameRequest request){
        userService.updateStaffName(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/admin/{id}")
    public ResponseEntity<Void> deleteStaff(@PathVariable(name = "id") Long id){
        userService.deleteStaff(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/register")
    public ResponseEntity<Void> registerNewUser(@Valid @RequestBody UserRegisterRequest request){
        userService.registerNewUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/name")
    public ResponseEntity<Void> updateName(@RequestBody @Valid NameChangeRequest request){
        userService.updateName(request);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("/phone")
    public ResponseEntity<Void> updatePhone(@RequestBody @Valid PhoneChangeRequest request){
        userService.updatePhone(request);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("/del-loc")
    public ResponseEntity<Void> updateDeliveryLocation(@RequestBody @Valid DelLocChangeRequest request){
        userService.updateDeliveryLocation(request);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("/address")
    public ResponseEntity<Void> updateAddress(@RequestBody @Valid AddressChangeRequest request){
        userService.updateAddress(request);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("/password")
    public ResponseEntity<Void> updatePassword(@RequestBody @Valid PasswordChangeRequest request){
        userService.updatePassword(request);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDto> handleUserNotFound(){
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(new ErrorDto("user not found"));
    }

    @ExceptionHandler(DuplicateUserException.class)
    public ResponseEntity<ErrorDto> handleDuplicateUser(){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorDto("Phone already exists"));
    }

    @ExceptionHandler(PasswordNotMatchException.class)
    public ResponseEntity<ErrorDto> handlePasswordNotMatch(){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorDto("old password doesn't match"));
    }
}
