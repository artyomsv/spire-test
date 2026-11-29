// TEST: M5 Kubernetes live check. Placeholder helper, not real data.
export function testM5Clamp(value: number, min: number, max: number): number {
  if (min > max) throw new Error("min must not exceed max");
  if (Number.isNaN(value)) return min;
  if (value < min) return min;
  if (value > max) return max;
  return value;
}
