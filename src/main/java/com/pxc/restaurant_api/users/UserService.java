package com.pxc.restaurant_api.users;

import com.pxc.restaurant_api.auth.AuthService;
import com.pxc.restaurant_api.users.dtos.*;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthService authService;

    public void registerNewUser(UserRegisterRequest request) {
        if(userRepository.existsByPhone(request.getPhone()))
            throw new DuplicateUserException();

        var user = new User();
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setAddress(request.getAddress());
        user.setDeliveryLocation(request.getDeliveryLocation());
        user.setUserRole(UserRole.CUSTOMER);

        System.out.println(request.getPhone());
        userRepository.save(user);
    }

    public UserDto getDetails() {
        var user = authService.getCurrentUser();
        if(user == null)
            throw new UserNotFoundException();

        var dto = new UserDto();
        dto.setName(user.getName());
        dto.setPhone(user.getPhone());
        dto.setAddress(user.getAddress());
        dto.setDeliveryLocation(user.getDeliveryLocation());

        return dto;
    }

    public void updateName(NameChangeRequest request) {
        var user = authService.getCurrentUser();
        if(user == null)
            throw new UserNotFoundException();

        user.setName(request.getName());
        userRepository.save(user);
    }

    public void updatePhone(PhoneChangeRequest request) {
        var user = authService.getCurrentUser();
        if(user == null)
            throw new UserNotFoundException();

        user.setPhone(request.getPhone());
        userRepository.save(user);
    }

    public void updateDeliveryLocation(DelLocChangeRequest request) {
        var user = authService.getCurrentUser();
        if(user == null)
            throw new UserNotFoundException();

        user.setDeliveryLocation(request.getDeliveryLocation());
        userRepository.save(user);
    }

    public void updateAddress(AddressChangeRequest request) {
        var user = authService.getCurrentUser();
        if(user == null)
            throw new UserNotFoundException();

        user.setAddress(request.getAddress());
        userRepository.save(user);
    }

    public void updatePassword(PasswordChangeRequest request) {
        var user = authService.getCurrentUser();
        if(user == null)
            throw new UserNotFoundException();

        var matched = passwordEncoder.matches(request.getOldPassword(), user.getPassword());
        if(!matched)
            throw new PasswordNotMatchException();

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    public List<UserStaffDto> getStaffs() {
        return userRepository.getStaffUsers();
    }

    public UserStaffDto createStaff(UserStaffRegisterRequest request) {
        if(userRepository.existsByPhone(request.getPhone()))
            throw new DuplicateUserException();

        var user = new User();
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setUserRole(UserRole.STAFF);

        userRepository.save(user);
        return new UserStaffDto(user.getId(), user.getName());
    }

    public void updateStaffName(Long id, UserStaffNameRequest request) {
        var user = userRepository
                .findById(id)
                .orElseThrow(UserNotFoundException::new);
        user.setName(request.getName());
        userRepository.save(user);
    }

    public void deleteStaff(Long id) {
        var user = userRepository
                .findById(id)
                .orElseThrow(UserNotFoundException::new);
        userRepository.delete(user);
    }
}
