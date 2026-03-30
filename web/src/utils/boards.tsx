import { createServerFn } from "@tanstack/react-start";

export const fetchTasks = createServerFn({ method: "GET" }).handler(
  async () => {
    const result = await fetch(`${process.env.BASE_API_URL}/tasks`);

    if (!result.ok) {
      throw new Error("Failed to fetch tasks");
    }

    const tasks = await result.json();

    return tasks as Task[];
  },
);
