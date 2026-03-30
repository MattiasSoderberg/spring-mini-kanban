import { Board } from "#/components/Board";
import { fetchTasks } from "#/utils/boards";
import { createFileRoute } from "@tanstack/react-router";

export const Route = createFileRoute("/boards")({
  loader: async () => fetchTasks(),
  component: Boards,
});

function Boards() {
  const tasks = Route.useLoaderData();

  return (
    <main className="w-full h-full p-4">
      <Board />
    </main>
  );
}
