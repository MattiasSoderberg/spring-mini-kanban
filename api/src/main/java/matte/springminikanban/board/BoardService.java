package matte.springminikanban.board;

import matte.springminikanban.task.TaskDto;

import java.util.List;
import java.util.UUID;

public interface BoardService {
    List<Board> find();
    Board findById(UUID id);
    Board create(Board board);
    void update(UUID id, Board board);
    void delete(UUID id);
}
