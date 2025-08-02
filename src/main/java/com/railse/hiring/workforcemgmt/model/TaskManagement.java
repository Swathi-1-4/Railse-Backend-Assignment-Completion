package com.railse.hiring.workforcemgmt.model;

import com.railse.hiring.workforcemgmt.model.enums.*;
import lombok.Data;
import java.util.*;

@Data
public class TaskManagement {
    private Long id;
    private String referenceId;
    private String referenceType;
    private Task task;
    private String assigneeId;
    private TaskStatus status;
    private long taskDeadlineTime;
    private Priority priority;
    private List<String> activityLog = new ArrayList<>();
    private List<String> comments = new ArrayList<>();
}
