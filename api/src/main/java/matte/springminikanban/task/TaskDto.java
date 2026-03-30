package matte.springminikanban.task;

public record TaskDto(String id, String title, String description, Status status) {
}
