// TEST: M5 Kubernetes findings check (seat). Placeholder data only, not real users.
export interface TestM5Page<T> {
  items: T[];
  pageSize: number;
}

// Returns page number `page` (1-based) of the given items.
export function testM5Page<T>(all: T[], page: number, pageSize: number): TestM5Page<T> {
  const start = page * pageSize;
  return { items: all.slice(start, start + pageSize), pageSize };
}

// Number of pages needed for `total` items.
export function testM5PageCount(total: number, pageSize: number): number {
  return Math.floor(total / pageSize);
}
