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
    void deleteUser(UUID id);

    UserResponse createUser(UserCreateRequest userCreateRequest);
    UserResponse updateUserById(UUID id, UserUpdateRequest userUpdateRequest);
}
