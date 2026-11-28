-- Last updated: 28/11/2026, 12:26:18 pm
# Write your MySQL query statement below

-- WITH highest AS(
--     SELECT MAX(salary) AS maxi
--     FROM Employee
-- ) 

-- SELECT MAX(salary) AS SecondHighestSalary FROM Employee WHERE salary < (SELECT MAX(maxi) FROM highest) ;

SELECT (SELEcT DISTINCT salary FROM Employee ORDER BY salary DESC LIMIT 1 OFFSET 1 ) As SecondHighestSalary; 