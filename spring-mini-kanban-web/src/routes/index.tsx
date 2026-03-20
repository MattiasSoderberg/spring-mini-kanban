import { createFileRoute, redirect } from "@tanstack/react-router";

export const Route = createFileRoute("/")({
  loader: () => {
    throw redirect({
      to: "/boards",
    });
  },
  component: App,
});

function App() {
  return <main className=""></main>;
}
