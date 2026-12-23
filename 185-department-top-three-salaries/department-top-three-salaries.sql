with cte as (
    select
        e.name,
        e.salary,
        e.departmentId, -- Added missing comma
        dense_rank() over (
            partition by e.departmentId
            order by e.salary desc
        ) as rnk
    from employee e
)

select 
    d.name as Department, -- Added missing comma
    r.name as Employee,   -- Added missing comma & alias
    r.salary as Salary
from cte r                -- Changed from 'rnk' to your CTE name 'cte'
join department d         -- Added alias 'd'
    on d.id = r.departmentId
where r.rnk <= 3;          -- Changed 'rank' to 'r.rnk'