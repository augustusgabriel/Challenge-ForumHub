package com.augustus.gabriel.ForumHub.user;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.augustus.gabriel.ForumHub.user.dtos.UserCreationDto;

@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface UserMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "topics", ignore = true)
    @Mapping(target = "replies", ignore = true)
    User fromDto(UserCreationDto dto);
}
