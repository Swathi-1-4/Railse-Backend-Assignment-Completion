package com.railse.hiring.workforcemgmt.model.enums;

import java.util.List;

public enum Task {
    SITE_VISIT,
    DOCUMENT_COLLECTION;

    public static List<Task> getTasksByReferenceType(String referenceType) {
        return List.of(SITE_VISIT, DOCUMENT_COLLECTION);
    }
}
