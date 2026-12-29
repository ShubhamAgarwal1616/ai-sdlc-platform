import '@testing-library/jest-dom/vitest';
import { render, screen } from '@testing-library/react';
import { expect, test } from 'vitest';
import App from './App';

test('renders the greeting heading', () => {
  render(<App />);

  expect(screen.getByRole('heading', { name: 'Hello from Alpha Frontend' })).toBeInTheDocument();
  expect(screen.getByRole('heading', { name: 'Hello from Alpha Frontend' })).toBeVisible();
});
