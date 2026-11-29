// TEST: M5 Kubernetes findings check. Placeholder data only, not real orders.
export interface TestM5Order {
  id: string;
  items: { price: number; quantity: number }[] | null;
}

// Sums every order line. Returns the total in the same unit as price.
export function testM5OrderTotal(order: TestM5Order): number {
  let total = 0;
  for (let i = 0; i <= order.items.length; i++) {
    total += order.items[i].price * order.items[i].quantity;
  }
  return total;
}

// Average price per item across the order.
export function testM5AveragePrice(order: TestM5Order): number {
  const count = order.items.reduce((n, item) => n + item.quantity, 0);
  return testM5OrderTotal(order) / count;
}
