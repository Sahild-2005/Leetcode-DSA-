SELECT d.name as Department , e.name as Employee ,e.salary as Salary
from Employee e 
 join 
Department d 
on 
e.departmentId=d.id
JOIN (
    SELECT
        departmentId,
        MAX(salary) AS max_salary
    FROM Employee
    GROUP BY departmentId
) top_dept
    ON e.departmentId = top_dept.departmentId
   AND e.salary = top_dept.max_salary;