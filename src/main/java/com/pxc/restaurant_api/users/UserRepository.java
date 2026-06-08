package com.pxc.restaurant_api.users;

import com.pxc.restaurant_api.users.dtos.UserStaffDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByPhone(String phone);

    boolean existsByPhone(String phone);

    @Query("""
           SELECT new
           com.pxc.restaurant_api.users.dtos.UserStaffDto(u.id, u.name)
           FROM User u WHERE u.userRole='STAFF'
           """)
    List<UserStaffDto> getStaffUsers();
}
