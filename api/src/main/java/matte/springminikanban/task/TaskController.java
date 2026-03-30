package matte.springminikanban.task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("${api.base-path}/" + "tasks")
public class TaskController {

    Logger logger = LoggerFactory.getLogger(TaskController.class);

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public List<TaskDto> getTasks() {
        logger.trace("Getting tasks");
        return service.find().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    public TaskDto getTaskById(@PathVariable String id) {
        Task task = service.findById(UUID.fromString(id));
        return toDto(task);
    }

    @PostMapping
    public TaskDto createTask(@RequestBody TaskDto taskDto) {
        Task createdTask = service.create(fromDto(taskDto));
        return toDto(createdTask);
    }

    @PatchMapping("/{id}")
    public void updateTask(@PathVariable String id, @RequestBody Map<String, String> body) {
        Status status = Status.valueOf(body.get("status"));
        service.update(UUID.fromString(id), status);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable String id) {
        service.delete(UUID.fromString(id));
    }

    private TaskDto toDto(Task task) {
        return new TaskDto(task.getId().toString(), task.getTitle(), task.getDescription(), task.getStatus());
    }

    private Task fromDto(TaskDto dto) {
        Task task = new Task();

        task.setTitle(dto.title());
        task.setDescription(dto.description());

        if (dto.status() != null) {
            task.setStatus(dto.status());
        }

        return task;
    }
}
