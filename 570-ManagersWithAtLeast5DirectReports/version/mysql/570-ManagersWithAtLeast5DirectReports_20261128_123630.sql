-- Last updated: 28/11/2026, 12:36:30 pm
# Write your MySQL query statement below

-- SELECT name FROM Employee WHERE id IN (SELECT managerID FROM Employee
-- GROUP BY managerID
-- HAVING COUNT(managerID)>= 5);

SELECT r.name FROM Employee e 
JOIN Employee r
ON e.managerID=r.id
GROUP BY e.managerID
HAVING COUNT(e.managerID)>= 5