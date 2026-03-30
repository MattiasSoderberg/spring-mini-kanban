interface Task {
  id: string;
  title: string;
  description: string;
  status: "TODO" | "ONGOING" | "DONE";
}
