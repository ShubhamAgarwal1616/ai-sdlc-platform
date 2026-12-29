import { expect, test } from 'vitest';
import manifest from '../package.json';

test('manifest declares the runtime dependencies', () => {
  expect(manifest.dependencies).toHaveProperty('react');
  expect(manifest.dependencies).toHaveProperty('react-dom');
});

test('manifest declares the vite and typescript dev dependencies', () => {
  expect(manifest.devDependencies).toHaveProperty('vite');
  expect(manifest.devDependencies).toHaveProperty('typescript');
});

test('manifest defines a build script', () => {
  expect(manifest.scripts).toHaveProperty('build');
});
