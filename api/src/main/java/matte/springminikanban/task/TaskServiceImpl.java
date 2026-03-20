package matte.springminikanban.task;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService{

    private final TaskRepository repository;

    public TaskServiceImpl(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<TaskDto> find() {
        return repository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public TaskDto findById(Long id) {
        Optional<Task> task = repository.findById(id);

        return task.map(value -> toDto((Task) value)).orElse(null);

    }

    @Override
    public TaskDto create(TaskDto taskDto) {
        Task task = toEntity(taskDto);

        return toDto(repository.save(task));
    }

    @Override
    public void update(Long id, TaskDto taskDto) {
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private TaskDto toDto(Task task) {
        return new TaskDto(task.getId(), task.getTitle(), task.getDescription(), task.getStatus());
    }

    private Task toEntity(TaskDto dto) {
        Task task = new Task();

        task.setTitle(dto.title());
        task.setDescription(dto.description());

        if (dto.status() != null) {
            task.setStatus(dto.status());
        }

        return task;
    }
}
