package com.projeto.clean_architecture.infrastructure.configuration;

import com.projeto.clean_architecture.application.gateways.UserGateway;
import com.projeto.clean_architecture.application.usecases.CreateUserUseCase;
import com.projeto.clean_architecture.infrastructure.controllers.FindAllUsersUseCase;
import com.projeto.clean_architecture.infrastructure.controllers.mapper.UserDtoMapper;
import com.projeto.clean_architecture.infrastructure.gateways.UserEntityMapper;
import com.projeto.clean_architecture.infrastructure.gateways.UserRepositoryGateway;
import com.projeto.clean_architecture.infrastructure.persistence.repository.UserJpaRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserConfig {

    @Bean
    public CreateUserUseCase createUserUseCase(UserGateway userGateway) {
        return new CreateUserUseCase(userGateway);
    }


    @Bean
    public FindAllUsersUseCase findAllUsersUseCase(UserGateway userGateway) {
        return new FindAllUsersUseCase(userGateway);
    }

    @Bean
    public UserGateway userGateway(UserJpaRepository userJpaRepository, UserEntityMapper userEntityMapper) {
        return new UserRepositoryGateway(userJpaRepository, userEntityMapper);
    }

    @Bean
    public UserEntityMapper userEntityMapper() {
        return new UserEntityMapper();
    }

    @Bean
    public UserDtoMapper userDtoMapper() {
        return new UserDtoMapper();
    }
}

