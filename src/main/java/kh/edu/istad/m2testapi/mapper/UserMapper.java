package kh.edu.istad.m2testapi.mapper;


import kh.edu.istad.m2testapi.dto.UserCreateRequest;
import kh.edu.istad.m2testapi.dto.UserResponse;
import kh.edu.istad.m2testapi.model.User;
import org.mapstruct.Mapper;

import java.util.UUID;


@Mapper(componentModel = "spring")
public interface UserMapper {
    static UserResponse mapUserCreateUserRequest(User userUpdate) {
        return null;
    }

    //what is source?
    //what is target?

    UserResponse mapUserToUserResponse(User user);

    User mapUserCreateUserRequest( UserCreateRequest userCreateRequest);
}

