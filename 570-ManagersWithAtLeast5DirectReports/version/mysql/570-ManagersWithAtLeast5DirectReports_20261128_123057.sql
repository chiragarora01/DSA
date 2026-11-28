-- Last updated: 28/11/2026, 12:30:57 pm
# Write your MySQL query statement below

SELECT name FROM Employee WHERE id IN (SELECT managerID FROM Employee
GROUP BY managerID
HAVING COUNT(managerID)>= 5);