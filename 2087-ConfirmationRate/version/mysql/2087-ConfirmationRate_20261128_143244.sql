-- Last updated: 28/11/2026, 2:32:44 pm
# Write your MySQL query statement below



SELECT s.user_id , COALESCE(ROUND((SUM(CASE WHEN c.action='confirmed' THEN 1 ELSE 0 END)) / (COUNT(c.action)) ,2),0) AS confirmation_rate FROM Signups s
LEFT JOIN Confirmations c
ON c.user_id = s.user_id
GROUP BY user_id