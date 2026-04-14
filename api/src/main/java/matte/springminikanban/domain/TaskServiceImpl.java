package matte.springminikanban.domain;

import matte.springminikanban.domain.model.Board;
import matte.springminikanban.domain.model.Status;
import matte.springminikanban.domain.model.Task;
import matte.springminikanban.exception.BoardNotFoundException;
import matte.springminikanban.exception.TaskNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService{

    private final static Logger logger = LoggerFactory.getLogger(TaskServiceImpl.class);

    private final TaskRepository taskRepository;
    private final BoardRepository boardRepository;

    public TaskServiceImpl(TaskRepository taskRepository, BoardRepository boardRepository) {
        this.taskRepository = taskRepository;
        this.boardRepository = boardRepository;
    }

    @Override
    public List<Task> find() {
        return taskRepository.findAll();
    }

    @Override
    public Task findById(String id) {
        return taskRepository.findById(id).orElseThrow(TaskNotFoundException::new);
    }

    @Override
    public Task create(String boardId, Task task) {
        Board board = boardRepository.findById(boardId).orElseThrow(BoardNotFoundException::new);
        task.setBoard(board);

        return taskRepository.save(task);
    }

    @Override
    public void update(String id, Status status) {
        Task existing = taskRepository.findById(id)
                .orElseThrow(TaskNotFoundException::new);

        logger.trace(String.valueOf(existing));
        existing.setStatus(status);
        taskRepository.save(existing);
    }

    @Override
    public void delete(String id) {
        findById(id);
        taskRepository.deleteById(id);
    }
}
