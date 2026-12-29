# Write your MySQL query statement below
Delete p1 
from Person p1
Inner join Person p2 
where p1.id > p2.id
and p1.email = p2.email;



-- Synced seamlessly with LeetHub Pro
-- Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
-- Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna