package com.example.b3.service;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service("taskService")
public class TaskServiceImpl implements TaskService {

    @Override
    public boolean isTaskOwner(UUID taskId, String username) {

        return username.equals("dev")
                || username.equals("qa");
    }

    @Override
    public String getTaskCreator(UUID taskId) {

        return "dev";
    }
}