# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def sortList(self, head: ListNode | None) -> ListNode | None:
        if not head or not head.next:
            return head

        length = 0
        curr = head
        while curr:
            length += 1
            curr = curr.next

        dummy = ListNode(0, head)
        step = 1
        while step < length:
            prev = dummy
            curr = dummy.next
            while curr:
                left = curr
                right = self._split(left, step)
                curr = self._split(right, step)
                prev = self._merge(left, right, prev)
            step *= 2

        return dummy.next

    def _split(self, head: ListNode | None, size: int) -> ListNode | None:
        if not head:
            return None
        for _ in range(size - 1):
            if not head.next:
                break
            head = head.next
        rest = head.next
        head.next = None
        return rest

    def _merge(
        self, l1: ListNode | None, l2: ListNode | None, prev: ListNode
    ) -> ListNode:
        curr = prev
        while l1 and l2:
            if l1.val <= l2.val:
                curr.next = l1
                l1 = l1.next
            else:
                curr.next = l2
                l2 = l2.next
            curr = curr.next
        curr.next = l1 or l2
        while curr.next:
            curr = curr.next
        return curr
