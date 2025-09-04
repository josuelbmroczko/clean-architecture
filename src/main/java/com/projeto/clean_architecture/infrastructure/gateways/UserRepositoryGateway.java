package com.projeto.clean_architecture.infrastructure.gateways;

import com.projeto.clean_architecture.application.gateways.UserGateway;
import com.projeto.clean_architecture.domain.entity.User;
import com.projeto.clean_architecture.domain.entity.UserEntity;
import com.projeto.clean_architecture.infrastructure.persistence.repository.UserJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class UserRepositoryGateway implements UserGateway {

    private final UserJpaRepository jpaRepository;
    private final UserEntityMapper userEntityMapper;

    public UserRepositoryGateway(UserJpaRepository jpaRepository, UserEntityMapper userEntityMapper) {
        this.jpaRepository = jpaRepository;
        this.userEntityMapper = userEntityMapper;
    }

    @Override
    public User createUser(User userDomain) {
        UserEntity userEntity = userEntityMapper.toEntity(userDomain);
        UserEntity savedEntity = jpaRepository.save(userEntity);
        return userEntityMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaRepository.findByEmail(email)
                .map(userEntityMapper::toDomain);
    }

    @Override
    public List<User> findAll() {
        return jpaRepository.findAll().stream()
                .map(userEntityMapper::toDomain)
                .collect(Collectors.toList());
    }
}