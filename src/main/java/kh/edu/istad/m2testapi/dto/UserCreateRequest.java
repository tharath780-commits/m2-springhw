package kh.edu.istad.m2testapi.dto;

public record UserCreateRequest(
        String username,
        String password,
        String email
) {

}
