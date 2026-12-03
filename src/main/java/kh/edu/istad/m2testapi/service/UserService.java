package kh.edu.istad.m2testapi.service;

import kh.edu.istad.m2testapi.dto.UserCreateRequest;
import kh.edu.istad.m2testapi.dto.UserResponse;
import kh.edu.istad.m2testapi.dto.UserUpdateRequest;
import kh.edu.istad.m2testapi.model.User;
import org.springframework.data.domain.Page;


import java.util.List;
import java.util.UUID;

public interface UserService {

    // logic

    Page<UserResponse> getAllUserWithPaging(int pageNumber, int pageSize);

    List <UserResponse> getAllUser();
    UserResponse getByID(UUID id);
    User createUser(User user);
    void deleteUser(UUID id);

    UserResponse createUser(UserCreateRequest request);
    UserResponse updateUser(UUID id, UserUpdateRequest request);
}
