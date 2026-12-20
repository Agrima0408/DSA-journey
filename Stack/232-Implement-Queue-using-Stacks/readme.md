# 232. Implement Queue using Stacks

**Difficulty:** Easy  
**Topics:** Stack, Design, Queue  
**Link:** [LeetCode 232 - Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/)

## Problem Statement

Implement a first in first out (**FIFO**) queue using only two stacks. The implemented queue should support all the functions of a normal queue (`push`, `peek`, `pop`, and `empty`).

Implement the `MyQueue` class:
- `void push(int x)` — Pushes element `x` to the back of the queue.
- `int pop()` — Removes the element from the front of the queue and returns it.
- `int peek()` — Returns the element at the front of the queue.
- `boolean empty()` — Returns `true` if the queue is empty, `false` otherwise.

### Notes
- You must use **only** standard operations of a stack: push to top, peek/pop from top, size, and is empty.
- Depending on your language, the stack may not be supported natively. You may simulate a stack using a list or deque as long as you use only a stack's standard operations.

## Example

```text
Input:
["MyQueue", "push", "push", "peek", "pop", "empty"]
[[], [1], [2], [], [], []]

Output:
[null, null, null, 1, 1, false]

Explanation:
MyQueue myQueue = new MyQueue();
myQueue.push(1); // queue is: [1]
myQueue.push(2); // queue is: [1, 2] (leftmost is front of the queue)
myQueue.peek();  // return 1
myQueue.pop();   // return 1, queue is [2]
myQueue.empty(); // return false
```

## Constraints

- `1 <= x <= 9`
- At most `100` calls will be made to `push`, `pop`, `peek`, and `empty`.
- All the calls to `pop` and `peek` are valid.

## Follow-up

Can you implement the queue such that each operation is **amortized $O(1)$** time complexity? In other words, performing `n` operations will take overall $O(n)$ time even if one of those operations may take longer.

---

## Approach (Two Stacks — Amortized $O(1)$)

Use two stacks (`ArrayDeque` in Java):
- **`st1` (Input Stack):** Handles all incoming `push` operations.
- **`st2` (Output Stack):** Handles `pop` and `peek` operations in FIFO order.

When `pop()` or `peek()` is called, we run `moveIfNeeded()`:
- Only if `st2` is empty, pop every element from `st1` and push it into `st2`. This reverses the order so the oldest element is now on top of `st2`.
- Because each element is moved from `st1` to `st2` **at most once**, the total work across `n` operations is $O(n)$, making each operation **amortized $O(1)$**.

## Complexity Analysis

| Operation | Time Complexity |
| :--- | :--- |
| `push(x)` | $O(1)$ |
| `pop()` | Amortized $O(1)$, Worst-case $O(n)$ |
| `peek()` | Amortized $O(1)$, Worst-case $O(n)$ |
| `empty()` | $O(1)$ |

- **Space Complexity:** $O(n)$ to store the elements across the two stacks.
