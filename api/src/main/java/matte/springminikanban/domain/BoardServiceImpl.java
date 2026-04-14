package matte.springminikanban.domain;

import matte.springminikanban.domain.model.Board;
import matte.springminikanban.domain.model.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoardServiceImpl implements BoardService{

    private final BoardRepository repository;

    public BoardServiceImpl(BoardRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Board> find() {
        return repository.findAll();
    }

    @Override
    public Board findById(String id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Board create(Board board) {
        return repository.save(board);
    }

    @Override
    public void update(String id, Board board) {
    }

    @Override
    public void delete(String id) {
        repository.deleteById(id);
    }

    public void addTask(String id, Task task) {

    }
}
