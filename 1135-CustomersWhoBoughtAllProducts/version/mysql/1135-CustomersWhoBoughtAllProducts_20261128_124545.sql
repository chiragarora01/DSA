-- Last updated: 28/11/2026, 12:45:45 pm
# Write your MySQL query statement below

SELECT customer_id FROM Customer 
GROUP BY customer_id
HAVING COUNT(DISTINCT product_key) = (SELECT COUNT(product_key) FROM Product);