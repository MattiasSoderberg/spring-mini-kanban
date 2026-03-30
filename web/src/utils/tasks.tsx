import { createServerFn } from "@tanstack/react-start";
import { queryOptions } from "@tanstack/react-query";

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

export const createTask = createServerFn({ method: "POST" })
  .inputValidator((data: { title: string; description: string }) => data)
  .handler(async ({ data }) => {
    const result = await fetch(`${process.env.BASE_API_URL}/tasks`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(data),
    });

    if (!result.ok) {
      throw new Error("Failed to create task");
    }

    const task = await result.json();

    return task as Task;
  });

export const updateTaskStatus = createServerFn({ method: "POST" })
  .inputValidator((data: { id: string; status: Task["status"] }) => data)
  .handler(async ({ data }) => {
    const res = await fetch(`${process.env.BASE_API_URL}/tasks/${data.id}`, {
      method: "PATCH",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ status: data.status }),
    });

    if (!res.ok) {
      throw new Error("Failed to update task");
    }

    return null;
  });

export const deleteTask = createServerFn({ method: "POST" })
  .inputValidator((data: { id: string }) => data)
  .handler(async ({ data }) => {
    const res = await fetch(`${process.env.BASE_API_URL}/tasks/${data.id}`, {
      method: "DELETE",
    });

    if (!res.ok) {
      throw new Error("Failed to delete task");
    }

    return null;
  });

export const taskQueryOptions = () =>
  queryOptions({
    queryKey: ["tasks"],
    queryFn: () => fetchTasks(),
  });
