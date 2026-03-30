package matte.springminikanban.board;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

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
    public Board findById(UUID id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Board create(Board board) {
        return repository.save(board);
    }

    @Override
    public void update(UUID id, Board board) {

    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
