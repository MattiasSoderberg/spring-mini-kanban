package matte.springminikanban.board;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/boards")
public class BoardController {

    private final BoardService service;

    public BoardController(BoardService service) {
        this.service = service;
    }

    @GetMapping
    public List<BoardDto> getAll() {
        List<Board> boards = service.find();
        return boards.stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    public BoardDto getById(@PathVariable UUID id) {
        Board board = service.findById(id);
        return toDto(board);
    }

    @PostMapping
    public BoardDto create(@RequestBody BoardDto dto) {
        Board board = service.create(fromDto(dto));
        return toDto(board);
    }

    private BoardDto toDto(Board board) {
        return new BoardDto(board.getId().toString(), board.getTitle(), board.getDescription());
    }

    private Board  fromDto(BoardDto dto) {
        Board board = new Board();

        board.setTitle(dto.title());
        board.setDescription(dto.description());

        return board;
    }
}
