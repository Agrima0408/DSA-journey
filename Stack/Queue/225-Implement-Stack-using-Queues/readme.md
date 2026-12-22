# 225. Implement Stack using Queues

**Difficulty:** Easy  
**Topics:** Stack, Design, Queue  
**Problem Link:** [LeetCode 225 - Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/)

## Problem Statement

Implement a last-in-first-out (**LIFO**) stack using only two queues. The implemented stack should support all the functions of a normal stack (`push`, `top`, `pop`, and `empty`).

Implement the `MyStack` class:
- `void push(int x)` — Pushes element `x` to the top of the stack.
- `int pop()` — Removes the element on the top of the stack and returns it.
- `int top()` — Returns the element on the top of the stack.
- `boolean empty()` — Returns `true` if the stack is empty, `false` otherwise.

### Notes
- You must use **only** standard operations of a queue: push to back, peek/pop from front, size, and is empty.
- Depending on your language, the queue may not be supported natively. You may simulate a queue using a list or deque (double-ended queue) as long as you use only a queue's standard operations.

## Example

```text
Input:
["MyStack", "push", "push", "top", "pop", "empty"]
[[], [1], [2], [], [], []]

Output:
[null, null, null, 2, 2, false]

Explanation:
MyStack myStack = new MyStack();
myStack.push(1); // stack is: [1]
myStack.push(2); // stack is: [1, 2] (top is 2)
myStack.top();   // return 2
myStack.pop();   // return 2, stack is [1]
myStack.empty(); // return false
```

## Constraints

- `1 <= x <= 9`
- At most `100` calls will be made to `push`, `pop`, `top`, and `empty`.
- All the calls to `pop` and `top` are valid.

## Follow-up

Can you implement the stack using only one queue?

---

## Approach (Two Queues — Costly `push`)

Maintain two `Queue<Integer>` instances (`ArrayDeque` in Java) so that `q1` always keeps elements in LIFO order (front = top of stack):
- If `q1` is empty, `offer(x)` directly into `q1`.
- Otherwise, `offer(x)` into `q2`, poll all elements from `q1` into `q2` so `x` sits in front, then swap `q1` and `q2` via `temp`.
- `pop()` and `top()` then become direct `poll()` and `peek()` calls on `q1`.

## Complexity Analysis

| Operation | Time Complexity |
| :--- | :--- |
| `push(x)` | $O(n)$ |
| `pop()` | $O(1)$ |
| `top()` | $O(1)$ |
| `empty()` | $O(1)$ |

- **Space Complexity:** $O(n)$ across `q1` and `q2`.

## Submission

- **Status:** Accepted (22 / 22 testcases passed)
- **Language:** Java
- **Runtime:** 1 ms (Beats 89.96%)
- **Memory:** 42.27 MB (Beats 67.40%)
- **Submitted:** Dec 22, 2026, 22:56 
