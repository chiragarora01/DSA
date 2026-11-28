-- Last updated: 28/11/2026, 2:46:10 pm
# Write your MySQL query statement below

WITH abc AS(SELECT d.name as Department , e.name as Employee , e.salary AS Salary, DENSE_RANK() OVER( PARTITION BY e.departmentID ORDER BY Salary DESC) AS ranking
FROM  Employee e 
LEFT JOIN Department d
ON e.departmentId = d.id)

SElECT Department, Employee, Salary FROM abc 
WHERE ranking <=3 ;