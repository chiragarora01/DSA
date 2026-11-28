-- Last updated: 28/11/2026, 1:11:12 pm
# Write your MySQL query statement below

-- SELECT d.name AS Department, e.name AS Employee , MAX(salary) as Salary 
-- FROM Department d
-- LEFT JOIN Employee e
-- ON d.id=e.departmentId
-- GROUP BY Department

SELECT d.name AS Department,
       e.name AS Employee,
       e.salary AS Salary
FROM Department d
JOIN Employee e
ON d.id = e.departmentId
WHERE (e.departmentId, e.salary) IN (
    SELECT departmentId, MAX(salary)
    FROM Employee
    GROUP BY departmentId
);