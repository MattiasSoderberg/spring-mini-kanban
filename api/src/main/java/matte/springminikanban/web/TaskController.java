package matte.springminikanban.web;

import matte.springminikanban.domain.TaskService;
import matte.springminikanban.domain.model.Status;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("${api.base-path}/" + "tasks")
public class TaskController {

    Logger logger = LoggerFactory.getLogger(TaskController.class);

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public TaskDto getTaskById(@PathVariable String id) {
        return TaskDto.fromTask(service.findById(id));
    }

    @PatchMapping("/{id}")
    public void updateTask(@PathVariable String id, @RequestBody Map<String, String> body) {
        Status status = Status.valueOf(body.get("status"));
        service.update(id, status);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable String id) {
        service.delete(id);
    }
}
