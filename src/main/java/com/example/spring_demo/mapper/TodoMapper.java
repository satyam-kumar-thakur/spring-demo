package com.example.spring_demo.mapper;

import java.util.List;

import org.mapstruct.Mapper;
// import org.mapstruct.MappingConstants;

import com.example.spring_demo.dto.TodoDTO;
import com.example.spring_demo.entity.Todo;

//using mapstruct for mapping between entity and dto
@Mapper(componentModel = "spring")
public interface TodoMapper {
    TodoDTO toDTO(Todo todo);
    List<TodoDTO> toDTOList(List<Todo> todos);
}
