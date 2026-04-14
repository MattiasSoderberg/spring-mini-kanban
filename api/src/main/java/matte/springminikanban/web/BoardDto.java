package matte.springminikanban.web;

import matte.springminikanban.domain.model.Board;
import matte.springminikanban.domain.model.Task;

import java.util.List;

public record BoardDto(String id, String title, String description, List<Task> tasks) {
    public static Board toBoard(BoardDto dto) {
        Board board = new Board();

        board.setTitle(dto.title());
        board.setDescription(dto.description());

        return board;
    }

    public static BoardDto fromBoard(Board board) {
        return new BoardDto(board.getId(), board.getTitle(), board.getDescription(), board.getTasks());
    }
}
