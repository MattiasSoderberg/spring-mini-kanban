import React from "react";
import { DragDropProvider, useDraggable, useDroppable } from "@dnd-kit/react";
import { formOptions, useForm } from "@tanstack/react-form";
import {
  createTask,
  deleteTask,
  taskQueryOptions,
  updateTaskStatus,
} from "#/utils/tasks";
import { useMutation, useQuery, useQueryClient } from "@tanstack/react-query";

export const taskLists: Task["status"][] = ["TODO", "ONGOING", "DONE"];

interface BoardProps extends React.ComponentProps<"div"> {
  tasks: Task[];
}

interface ListProps extends BoardProps {
  title: string;
}

interface TaskCardProps extends React.ComponentProps<"div"> {
  task: Task;
}

export const Board = () => {
  const { data: tasks = [] } = useQuery(taskQueryOptions());

  const queryClient = useQueryClient();

  const updateMutation = useMutation({
    mutationFn: updateTaskStatus,

    onMutate: async ({ data }) => {
      await queryClient.cancelQueries({ queryKey: ["tasks"] });

      const previous = queryClient.getQueryData<Task[]>(["tasks"]);

      queryClient.setQueryData(["tasks"], (old: Task[] = []) =>
        old.map((t) => (t.id === data.id ? { ...t, status: data.status } : t)),
      );

      return { previous };
    },

    onError: (_err, _vars, context) => {
      queryClient.setQueryData(["tasks"], context?.previous);
    },

    onSettled: () => {
      queryClient.invalidateQueries({ queryKey: ["tasks"] });
    },
  });

  const handleDragEnd = async (event: any) => {
    if (event.canceled) {
      return;
    }

    const taskId = event.operation.source.id;
    const newStatus = event.operation.target.id;

    try {
      await updateMutation.mutateAsync({
        data: { id: taskId, status: newStatus },
      });
    } catch (err) {
      console.error("Error updating status", err);
    }
  };

  return (
    <DragDropProvider onDragEnd={handleDragEnd}>
      <div className="w-full h-full flex justify-between gap-10 p-10 border boarder-black rounded-xl overflow-hidden">
        {taskLists.map((list) => (
          <TaskList
            key={list}
            title={list}
            tasks={tasks.filter((task: Task) => task.status === list)}
          />
        ))}
      </div>
    </DragDropProvider>
  );
};

const TaskList = ({ title, tasks }: ListProps) => {
  const { ref } = useDroppable({ id: title });

  return (
    <div className="w-full h-full flex-1 border rounded-xl overflow-hidden">
      <div className="w-full p-2 border-b bg-gray-200">
        <h2 className="text-xl">{title}</h2>
      </div>
      <div
        ref={ref}
        className="w-full h-full flex flex-col gap-4 p-4 bg-gray-100 overflow-y-auto"
      >
        {tasks.length > 0 &&
          tasks.map((task) => <TaskCard key={task.id} task={task} />)}
        {title === "TODO" && <AddTaskForm />}
      </div>
    </div>
  );
};

const TaskCard = ({ task }: TaskCardProps) => {
  const { ref } = useDraggable({ id: task.id });
  const queryClient = useQueryClient();

  const deleteMutation = useMutation({
    mutationFn: deleteTask,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["tasks"] });
    },
  });

  const handleDelete = async () => {
    try {
      await deleteMutation.mutateAsync({ data: { id: task.id } });
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div
      ref={ref}
      className="w-full p-4 border bg-white rounded-lg shadow-md cursor-grab relative"
    >
      <button
        onClick={handleDelete}
        className="absolute top-2 right-2 border rounded py-1 px-2 text-sm"
      >
        {deleteMutation.isPending ? "..." : "X"}
      </button>

      <h3 className="font-semibold">{task.title}</h3>
      <p>{task.description}</p>
    </div>
  );
};

const AddTaskForm = () => {
  const queryClient = useQueryClient();
  const formOpts = formOptions({
    defaultValues: { title: "", description: "" },
  });
  const form = useForm({
    ...formOpts,
    onSubmit: async ({ value }) => {
      console.log(value);
      await createTask({ data: value });
      queryClient.invalidateQueries({ queryKey: ["tasks"] });
      form.reset();
    },
  });

  return (
    <div className="w-full p-4 border bg-white rounded-lg relative">
      <form
        className="flex flex-col items-start gap-2"
        onSubmit={(e) => {
          e.preventDefault();
          e.stopPropagation();
          form.handleSubmit();
        }}
      >
        <h2 className="text-lg">New Task</h2>
        <div className="w-full flex flex-col gap-2">
          <form.Field
            name="title"
            children={(field) => {
              return <Input field={field} />;
            }}
          />
          <form.Field
            name="description"
            children={(field) => {
              return <Input field={field} />;
            }}
          />
        </div>
        <button
          type="submit"
          className="border rounded py-1 px-4 cursor-pointer"
        >
          Add
        </button>
      </form>
    </div>
  );
};

const Input = ({ field }: { field: any }) => (
  <input
    className="border p-1"
    id={field.name}
    name={field.name}
    value={field.state.value}
    onBlur={field.handleBlur}
    onChange={(e) => field.handleChange(e.target.value)}
  />
);
