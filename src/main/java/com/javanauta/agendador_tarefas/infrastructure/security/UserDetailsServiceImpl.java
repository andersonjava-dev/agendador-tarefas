package com.javanauta.agendador_tarefas.infrastructure.security;


import com.javanauta.agendador_tarefas.businnes.dto.UsuarioDTORecord;
import com.javanauta.agendador_tarefas.infrastructure.security.client.UsuarioClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl {

@Autowired
  private UsuarioClient client;

    // Implementação do método para carregar detalhes do usuário pelo e-mail

    public UserDetails carregaDadosUsuario(String email, String token){


        UsuarioDTORecord usuarioDTORecord = client.buscaUsuarioPorEmail(email, token);
        return User
                .withUsername(usuarioDTORecord.email()) // Define o nome de usuário como o e-mail
                .password(usuarioDTORecord.senha()) // Define a senha do usuário
                .build(); // Constrói o objeto UserDetails
    }
}
