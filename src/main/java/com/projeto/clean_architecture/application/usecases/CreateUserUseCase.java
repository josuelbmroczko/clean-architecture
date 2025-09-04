package com.projeto.clean_architecture.application.usecases;

import com.projeto.clean_architecture.application.gateways.UserGateway;
import com.projeto.clean_architecture.domain.entity.User;

public class CreateUserUseCase {

    private final UserGateway userGateway;

    public CreateUserUseCase(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public User execute(User user) {
        if (userGateway.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email já cadastrado!");
        }
        return userGateway.createUser(user);
    }
}
