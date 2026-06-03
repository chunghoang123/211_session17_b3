package com.example.b3.service;

import java.util.UUID;

public interface TaskService {

    boolean isTaskOwner(UUID taskId, String username);

    String getTaskCreator(UUID taskId);
}