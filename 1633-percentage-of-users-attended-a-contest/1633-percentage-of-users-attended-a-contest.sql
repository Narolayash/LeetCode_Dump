/* Write your T-SQL query statement below */

DECLARE @UserCount INT;
SELECT @UserCount = COUNT(user_id) FROM Users;

SELECT contest_id, ROUND((COUNT(user_id) * 100.0 / @UserCount), 2) as percentage 
FROM Register
GROUP BY contest_id
ORDER BY percentage DESC, contest_id ASC
