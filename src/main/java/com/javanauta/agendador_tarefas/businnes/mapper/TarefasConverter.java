package com.javanauta.agendador_tarefas.businnes.mapper;

import com.javanauta.agendador_tarefas.businnes.dto.TarefasDTORecord;
import com.javanauta.agendador_tarefas.infrastructure.entity.TarefasEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TarefasConverter {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "dataCriacao", target = "dataCriacao")
    @Mapping(source = "dataEvento", target = "dataEvento")


    TarefasEntity paraTarefaEntity(TarefasDTORecord dto);


    TarefasDTORecord paraTarefaDTO(TarefasEntity entity);

    List<TarefasDTORecord> paraListaTarefasDTO(List<TarefasEntity> entity);

    List<TarefasEntity> paraListaTarefasEntity(List<TarefasDTORecord> dto);

}

