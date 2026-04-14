package matte.springminikanban.domain;

import matte.springminikanban.domain.model.Board;

import java.util.List;

public interface BoardService {
    List<Board> find();
    Board findById(String id);
    Board create(Board board);
    void update(String id, Board board);
    void delete(String id);
}
