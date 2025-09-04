package com.projeto.clean_architecture.infrastructure.controllers;

import com.projeto.clean_architecture.application.gateways.UserGateway;
import com.projeto.clean_architecture.domain.entity.User;

import java.util.List;

public class FindAllUsersUseCase {
    private final UserGateway userGateway;

    public FindAllUsersUseCase(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public List<User> execute() {
        return this.userGateway.findAll();
    }
}
