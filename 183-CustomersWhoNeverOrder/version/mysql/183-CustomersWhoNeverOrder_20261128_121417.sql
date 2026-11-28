-- Last updated: 28/11/2026, 12:14:17 pm
# Write your MySQL query statement below

SELECT c.name as Customers
FROM Customers c
LEFT JOIN Orders o
ON c.id=o.customerId
WHERE o.id IS NULL;