package com.javanauta.agendador_tarefas.businnes;


import com.javanauta.agendador_tarefas.businnes.dto.TarefasDTORecord;
import com.javanauta.agendador_tarefas.businnes.mapper.TarefasConverter;
import com.javanauta.agendador_tarefas.businnes.mapper.TarefasUpdateConverter;
import com.javanauta.agendador_tarefas.infrastructure.entity.TarefasEntity;
import com.javanauta.agendador_tarefas.infrastructure.enums.StatusNotificacaoEnum;
import com.javanauta.agendador_tarefas.infrastructure.exceptions.ResourceNotFoundException;
import com.javanauta.agendador_tarefas.infrastructure.repository.TarefasRepository;
import com.javanauta.agendador_tarefas.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefasService {

    private final TarefasRepository tarefasRepository;
    private final TarefasConverter tarefasConverter;
    private final JwtUtil jwtUtil;
    private final TarefasUpdateConverter tarefasUpdateConverter;


    public TarefasDTORecord gravarTarefas(TarefasDTORecord dto, String token) {
        String email = jwtUtil.extrairEmailToken(token.substring(7));
        TarefasDTORecord dtoFinal = new TarefasDTORecord(null, dto.nomeTarefa(),
                dto.descricao(), LocalDateTime.now(), dto.dataEvento(), email, null,
                StatusNotificacaoEnum.PENDENTE);

        TarefasEntity entity = tarefasConverter.paraTarefaEntity(dtoFinal);

        return tarefasConverter.paraTarefaDTO(tarefasRepository.save(entity));

    }

    public List<TarefasDTORecord> buscarTarefasAgendadaPorPeriodo(LocalDateTime dataInicial, LocalDateTime dataFinal) {
        return tarefasConverter.paraListaTarefasDTO(
                tarefasRepository.findByDataEventoBetween(dataInicial, dataFinal));
    }

    public List<TarefasDTORecord> buscarTarefasPorEmail(String token) {
        String email = jwtUtil.extrairEmailToken(token.substring(7));
        return tarefasConverter.paraListaTarefasDTO(tarefasRepository.findByEmailUsuario(email));
    }

    public void deleteTarefaPorId(String id) {
        try {
            tarefasRepository.deleteById(id);
        } catch (ResourceNotFoundException e) {
            throw new RuntimeException("Erro ao deletar tarefa por id, id inexistente " + id, e.getCause());
        }
    }

    public TarefasDTORecord alteraStatus(StatusNotificacaoEnum status, String id) {
        try {

            TarefasEntity entity = tarefasRepository.findById(id).orElseThrow(()
                    -> new ResourceNotFoundException("Tarefa não encontrada" + id));
            entity.setStatusNotificacaoEnum(status);
            return tarefasConverter.paraTarefaDTO(tarefasRepository.save(entity));
        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException("Id da tarefa não encontrado" + id, e.getCause());
        }
    }

    public TarefasDTORecord updateTarefas(String id, TarefasDTORecord dto) {
        try {
            TarefasEntity entity = tarefasRepository.findById(id).orElseThrow(()
                    -> new ResourceNotFoundException("Tarefa não encontrada"));
            return tarefasConverter.paraTarefaDTO(tarefasRepository.save(
                    tarefasUpdateConverter.updateTarefas(dto, entity)));
        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException("Tarefa não encontrada ", e.getCause());
        }
    }
}
