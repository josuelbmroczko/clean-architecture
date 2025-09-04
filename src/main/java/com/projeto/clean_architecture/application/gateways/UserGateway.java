package com.projeto.clean_architecture.application.gateways;


import com.projeto.clean_architecture.domain.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserGateway {
    User createUser(User user);
    Optional<User> findByEmail(String email);
    List<User> findAll(); // Adicionado para a busca
}