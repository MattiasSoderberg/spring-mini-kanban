enum Status {
  TODO,
  ONGOING,
  DONE,
}

interface Task {
  id: number;
  title: string;
  description: string;
  status: Status;
}
