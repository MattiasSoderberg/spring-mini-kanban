package matte.springminikanban.task;

import java.util.List;

public interface TaskService {
    List<TaskDto> find();
    TaskDto findById(Long id);
    TaskDto create(TaskDto taskDto);
    void update(Long id, TaskDto taskDto);
    void delete(Long id);
}
