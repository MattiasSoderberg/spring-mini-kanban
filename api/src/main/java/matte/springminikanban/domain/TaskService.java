package matte.springminikanban.domain;

import matte.springminikanban.domain.model.Status;
import matte.springminikanban.domain.model.Task;

import java.util.List;

public interface TaskService {
    List<Task> find();
    Task findById(String id);
    Task create(String boardId, Task task);
    void update(String id, Status status);
    void delete(String id);
}
