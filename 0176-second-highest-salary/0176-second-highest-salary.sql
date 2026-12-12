# Write your MySQL query statement below

select max(salary) as SecondHighestSalary
from
(
select id, salary, dense_rank() over 
(
    order by salary desc
)
as rnk
from Employee
) as t
where t.rnk=2