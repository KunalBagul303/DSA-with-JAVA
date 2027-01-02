# Daily Java DSA Practice

An automatically generated Java DSA challenge each day. These are **practice prompts**, not claimed solved problems.

## 2026-12-18 - Two Sum

**Problem:** Find two indices whose values add to a target.

**Suggested Java method:** int[] twoSum(int[] nums, int target)

**Hint:** Use a HashMap for previously seen values.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2026-12-19 - Reverse an Array

**Problem:** Reverse an integer array in place.

**Suggested Java method:** void reverse(int[] nums)

**Hint:** Swap elements with two pointers.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2026-12-20 - Palindrome String

**Problem:** Check whether a string reads the same backward and forward.

**Suggested Java method:** boolean isPalindrome(String s)

**Hint:** Compare both ends using two pointers.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

**Solution:** [PalindromeString.java](Daily%20Java%20DSA%20Solutions/2026-12-20_PalindromeString.java)

---

## 2026-12-21 - Maximum Subarray

**Problem:** Find the maximum sum of any nonempty contiguous subarray.

**Suggested Java method:** int maxSubArray(int[] nums)

**Hint:** At each position, choose between starting a new subarray and extending the previous one.

**Practice:** Implement Kadane's algorithm in O(n) time and O(1) extra space. Assume the array is nonempty and all sums fit in an int.

**Test cases:**

| Input | Expected sum | Best subarray |
| --- | ---: | --- |
| `[-2, 1, -3, 4, -1, 2, 1, -5, 4]` | 6 | `[4, -1, 2, 1]` |
| `[-8, -3, -6]` | -3 | `[-3]` |
| `[5]` | 5 | `[5]` |

---

## 2026-12-22 - Binary Search

**Problem:** Find the index of a target in a sorted array, or -1.

**Suggested Java method:** int binarySearch(int[] nums, int target)

**Hint:** Halve the search interval each step.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2026-12-23 - Move Zeroes

**Problem:** Move all zeros to the end while preserving the order of other values.

**Suggested Java method:** void moveZeroes(int[] nums)

**Hint:** Keep a write pointer for nonzero items.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2026-12-24 - Anagram Check

**Problem:** Check if two lowercase strings have identical character frequencies.

**Suggested Java method:** boolean isAnagram(String a, String b)

**Hint:** Use a frequency array of length 26.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2026-12-25 - Longest Unique Substring

**Problem:** Find the longest substring with no repeated characters.

**Suggested Java method:** int lengthOfLongestSubstring(String s)

**Hint:** Use a sliding window.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2026-12-26 - Merge Sorted Arrays

**Problem:** Merge two sorted integer arrays into one sorted array.

**Suggested Java method:** int[] merge(int[] a, int[] b)

**Hint:** Walk through both arrays with pointers.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2026-12-27 - Valid Parentheses

**Problem:** Check whether brackets are correctly matched and nested.

**Suggested Java method:** boolean isValid(String s)

**Hint:** Use a stack.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2026-12-28 - Next Greater Element

**Problem:** For each value, find the next greater value to its right or -1.

**Suggested Java method:** int[] nextGreater(int[] nums)

**Hint:** Use a monotonic stack.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2026-12-29 - Count Set Bits

**Problem:** Count set bits in the binary representation of an integer.

**Suggested Java method:** int countBits(int n)

**Hint:** Clear the lowest set bit repeatedly.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2026-12-30 - Missing Number

**Problem:** Find the missing value in an array containing distinct values from 0 to n.

**Suggested Java method:** int missingNumber(int[] nums)

**Hint:** Use XOR or arithmetic sums.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2026-12-31 - Remove Duplicates

**Problem:** Keep unique values in place in a sorted array and return their count.

**Suggested Java method:** int removeDuplicates(int[] nums)

**Hint:** Use read and write pointers.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2027-01-01 - Reverse Linked List

**Problem:** Reverse a singly linked list.

**Suggested Java method:** ListNode reverseList(ListNode head)

**Hint:** Track previous, current, and next nodes.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

## 2027-01-02 - Linked List Cycle

**Problem:** Check if a singly linked list contains a cycle.

**Suggested Java method:** boolean hasCycle(ListNode head)

**Hint:** Use slow and fast pointers.

**Practice:** Implement the solution, test it, and explain its time and space complexity.

---

