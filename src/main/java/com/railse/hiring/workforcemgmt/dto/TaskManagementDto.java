package com.railse.hiring.workforcemgmt.dto;

import com.railse.hiring.workforcemgmt.model.enums.*;
import lombok.Data;
import java.util.List;

@Data
public class TaskManagementDto {
    private Long id;
    private Task task;
    private String assigneeId;
    private TaskStatus status;
    private Priority priority;
    private List<String> activityLog;
    private List<String> comments;
}
