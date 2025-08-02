package com.railse.hiring.workforcemgmt.dto;

import com.railse.hiring.workforcemgmt.model.enums.Task;
import lombok.Data;

@Data
public class TaskCreateRequest {
    private String referenceId;
    private String referenceType;
    private Task task;
    private String assigneeId;
    private long taskDeadlineTime;
}
