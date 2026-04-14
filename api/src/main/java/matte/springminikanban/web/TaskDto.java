package matte.springminikanban.web;

import matte.springminikanban.domain.model.Status;
import matte.springminikanban.domain.model.Task;

public record TaskDto(String id, String title, String description, Status status) {
    public static Task toTask(TaskDto dto) {
        Task task = new Task();

        task.setTitle(dto.title());
        task.setDescription(dto.description());

        if (dto.status() != null) {
            task.setStatus(dto.status());
        }

        return task;
    }

    public static TaskDto fromTask(Task task) {
        return new TaskDto(task.getId(), task.getTitle(), task.getDescription(), task.getStatus());
    }
}
