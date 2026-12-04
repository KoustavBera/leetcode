select visited_on, total_amount as amount,
round(total_amount/7, 2) as average_amount
from (
select *, sum(daily_amount) over 
(
    order by visited_on
    rows between 6 preceding and current row
) as total_amount
from (
select visited_on, sum(amount) as daily_amount
from Customer
group by visited_on
) as t
) as u
limit 10000000000 offset 6