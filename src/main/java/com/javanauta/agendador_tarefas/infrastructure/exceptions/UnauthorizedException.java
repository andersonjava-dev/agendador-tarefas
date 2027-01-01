package com.javanauta.agendador_tarefas.infrastructure.exceptions;

import org.apache.tomcat.util.http.parser.Authorization;

import javax.naming.AuthenticationException;

public class UnauthorizedException extends AuthenticationException {

    public UnauthorizedException(String mensagem, Throwable throwable){
        super(mensagem);
    }
    public UnauthorizedException(String mensagem){
        super(mensagem);
    }
}
