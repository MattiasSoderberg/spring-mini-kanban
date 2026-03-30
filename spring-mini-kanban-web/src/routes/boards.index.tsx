import { createFileRoute } from "@tanstack/react-router";

export const Route = createFileRoute("/boards/")({
  component: BoardsIndexComponent,
});

function BoardsIndexComponent() {
  return <div>Hello "/boards/"!</div>;
}
