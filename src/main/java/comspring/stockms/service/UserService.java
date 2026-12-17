package comspring.stockms.service;

import comspring.stockms.dto.UserCreateRequest;
import comspring.stockms.dto.UserResponse;
import comspring.stockms.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    public Page<UserResponse> getAllUserWithPagi(int pageNumber, int pageSize);

    public List<UserResponse> getAllUser();

    public UserResponse getByUserId(UUID id);

    void deleteById(UUID id);

    UserResponse createUser(UserCreateRequest request);

    UserResponse updateById(UUID id, UserUpdateRequest request);
}
