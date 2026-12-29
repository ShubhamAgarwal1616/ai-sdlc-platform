# ai-sdlc-platform

A minimal React 18 + TypeScript single-page app built with Vite.

## Prerequisites

- Node.js 22 (the version is pinned in `.nvmrc`; with nvm run `nvm use`)

## Setup

```sh
npm install
```

## Run

```sh
npm run dev
```

Then open the URL Vite prints (http://localhost:5173 by default).

## Commands

| Command             | What it does                                         |
| ------------------- | ---------------------------------------------------- |
| `npm run build`     | Type-checks the project, then produces a production build in `dist/` |
| `npm run preview`   | Serves the production build locally                  |
| `npm run typecheck` | Runs TypeScript in check-only mode for `src` and the Node-side config |
| `npm test`          | Runs the Vitest suite with V8 coverage               |
| `npm run lint`      | Runs ESLint                                          |
| `npm run format`    | Formats the repository with Prettier                 |
