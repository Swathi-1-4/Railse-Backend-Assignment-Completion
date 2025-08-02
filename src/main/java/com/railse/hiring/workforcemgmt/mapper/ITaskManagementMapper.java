package com.railse.hiring.workforcemgmt.mapper;

import com.railse.hiring.workforcemgmt.dto.TaskManagementDto;
import com.railse.hiring.workforcemgmt.model.TaskManagement;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ITaskManagementMapper {
    TaskManagementDto modelToDto(TaskManagement task);
    List<TaskManagementDto> modelListToDtoList(List<TaskManagement> tasks);
}
