package com.study.taskmanager.observer;

import com.study.taskmanager.Task;
import com.study.taskmanager.TaskStatus;

public record TaskEvent (
        TaskEventType type,
        Task task,
        TaskStatus previousStatus
) {}