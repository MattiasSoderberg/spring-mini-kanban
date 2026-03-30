package matte.springminikanban.task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService{

    private final static Logger logger = LoggerFactory.getLogger(TaskServiceImpl.class);

    private final TaskRepository repository;

    public TaskServiceImpl(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Task> find() {
        return repository.findAll();
    }

    @Override
    public Task findById(UUID id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Task create(Task task) {

        return repository.save(task);
    }

    @Override
    public void update(UUID id, Status status) {
        Task existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        logger.trace(String.valueOf(existing));
        existing.setStatus(status);
        repository.save(existing);
    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
