package comspring.stockms.controller;


import comspring.stockms.dto.UserCreateRequest;
import comspring.stockms.dto.UserResponse;
import comspring.stockms.dto.UserUpdateRequest;
import comspring.stockms.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public Page<UserResponse> getAllUsersWithPagi(
            @RequestParam (required = false, defaultValue = "0") int pageNumber,
            @RequestParam (required = false, defaultValue = "25") int pageSize

    ) {

        return userService.getAllUserWithPagi(pageNumber, pageSize);

    }


    @GetMapping("{id}")
    public UserResponse getUserById(
            @PathVariable UUID id
    ){

        return userService.getByUserId(id);

    };

    @PostMapping
    public UserResponse createUser(
            @Valid
                @RequestBody UserCreateRequest request){
        return userService.createUser(request);
    }

    @DeleteMapping("{id}")
    public void deleteById(@PathVariable UUID id){
        userService.deleteById(id);
    }

    @PatchMapping("{id}")
    public UserResponse updateById(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest request
            )
    {
        return userService.updateById(id, request);
    }

}
