package matte.springminikanban.web;

import matte.springminikanban.domain.model.Board;
import matte.springminikanban.domain.BoardService;
import matte.springminikanban.domain.TaskService;
import matte.springminikanban.domain.model.Task;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("${api.board-path}")
public class BoardController {

    private final BoardService boardService;
    private final TaskService taskService;

    public BoardController(BoardService boardService, TaskService taskService) {
        this.boardService = boardService;
        this.taskService = taskService;
    }

    @GetMapping
    public List<BoardDto> getAll() {
        List<Board> boards = boardService.find();
        return boards.stream().map(BoardDto::fromBoard).toList();
    }

    @GetMapping("/{id}")
    public BoardDto getById(@PathVariable String id) {
        Board board = boardService.findById(id);
        return BoardDto.fromBoard(board);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BoardDto create(@RequestBody BoardDto dto) {
        Board board = boardService.create(BoardDto.toBoard(dto));
        return BoardDto.fromBoard(board);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBoard(@PathVariable String id) {
        boardService.delete(id);
    }

    @PostMapping("/{id}/tasks")
    @ResponseStatus(HttpStatus.CREATED)
    public TaskDto addTask(@PathVariable String id, @RequestBody TaskDto dto) {
        Task task = taskService.create(id, TaskDto.toTask(dto));
        return TaskDto.fromTask(task);
    }
}
