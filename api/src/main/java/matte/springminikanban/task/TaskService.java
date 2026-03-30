package matte.springminikanban.task;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    List<Task> find();
    Task findById(UUID id);
    Task create(Task task);
    void update(UUID id, Status status);
    void delete(UUID id);
}
