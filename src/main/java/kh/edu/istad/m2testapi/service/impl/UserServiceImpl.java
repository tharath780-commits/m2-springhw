package kh.edu.istad.m2testapi.service.impl;

import kh.edu.istad.m2testapi.dto.UserCreateRequest;
import kh.edu.istad.m2testapi.dto.UserResponse;
import kh.edu.istad.m2testapi.dto.UserUpdateRequest;
import kh.edu.istad.m2testapi.mapper.UserMapper;
import kh.edu.istad.m2testapi.model.User;
import kh.edu.istad.m2testapi.repository.UserRepository;
import kh.edu.istad.m2testapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;


    @Override
    public Page<UserResponse> getAllUserWithPaging(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return userRepository.findAll(pageable)
                .map(userMapper::mapUserToUserResponse);
    }

    @Override
    public List<UserResponse> getAllUser() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }


    @Override
    public UserResponse getByID(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"
                        ));
    }

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(UUID id) {
        if (!userRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not Found");
        }
        userRepository.deleteById(id);
    }
    @Override
    public UserResponse createUser(UserCreateRequest request) {

        if (userRepository.existsByUsername(request.username())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Username already exists"
            );
        }
        User user = userMapper.mapUserCreateUserRequest(request);

        user.setIsActive(true);

        User savedUser = userRepository.save(user);

        return userMapper.mapUserToUserResponse(savedUser);
    }

    @Override
    public UserResponse updateUser(UUID id, UserUpdateRequest request) {
        User userUpdate = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        if (!userUpdate.getUsername().equals(request.username())
                && userRepository.existsByUsername(request.username())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Username already exists");
        }

        return userMapper.mapUserToUserResponse(
                userRepository.save(userUpdate)
        );
    }
    }


