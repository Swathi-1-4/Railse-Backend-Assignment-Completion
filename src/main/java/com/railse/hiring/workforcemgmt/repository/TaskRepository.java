package com.railse.hiring.workforcemgmt.repository;

import com.railse.hiring.workforcemgmt.model.TaskManagement;
import java.util.*;

public interface TaskRepository {
    TaskManagement save(TaskManagement task);
    Optional<TaskManagement> findById(Long id);
    List<TaskManagement> findAll();
    List<TaskManagement> findByReferenceIdAndReferenceType(String referenceId, String referenceType);
    List<TaskManagement> findByAssigneeIdIn(List<String> assignees);
}
