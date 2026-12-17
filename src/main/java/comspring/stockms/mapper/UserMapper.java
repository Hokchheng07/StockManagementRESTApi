package comspring.stockms.mapper;


import comspring.stockms.domain.User;
import comspring.stockms.dto.UserCreateRequest;
import comspring.stockms.dto.UserResponse;
import org.mapstruct.Mapper;

@Mapper (componentModel = "spring" )

public interface UserMapper {


    UserResponse toUserResponse(User user);


    User fromCreateUserRequest(UserCreateRequest userCreateRequest);

}
