package com.projeto.clean_architecture.infrastructure.gateways;

import com.projeto.clean_architecture.domain.entity.User;
import com.projeto.clean_architecture.domain.entity.UserEntity;

public class UserEntityMapper {
    public UserEntity toEntity(User userDomain) {
        return new UserEntity(userDomain.getId(), userDomain.getUsername(), userDomain.getEmail());
    }

    public User toDomain(UserEntity userEntity) {
        return new User(userEntity.getId(), userEntity.getUsername(), userEntity.getEmail());
    }
}