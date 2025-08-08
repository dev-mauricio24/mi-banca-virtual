package com.mibancavirtual.utils.helpers;

import com.mibancavirtual.persistence.entity.User;
import com.mibancavirtual.presentation.dto.response.auth.AuthResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(
            target = "fullName",
            expression = "java(user.getCustomer() != null ? " +
                    "user.getCustomer().getFirstName() + \" \" + user.getCustomer().getLastName() : null)"
    )
    @Mapping(target = "email", source = "customer.email")
    AuthResponseDTO mapUserToDto(User user);
}
