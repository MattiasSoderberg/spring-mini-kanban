package matte.springminikanban.task;

public record TaskDto(Long id, String title, String description, Status status) {
}
