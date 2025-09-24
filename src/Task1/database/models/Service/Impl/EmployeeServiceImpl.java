package Task1.database.models.Service.Impl;

import Task1.database.models.Service.Employee;
import Task1.database.Database;

import java.util.List;

public class EmployeeServiceImpl implements Employee {
    @Override
    public void create(Employee employee) {
        Database.employees.add((Task1.database.models.Employee) employee);
    }

    @Override
    public List<Task1.database.models.Employee> readAll() {
        return Database.employees;
    }

    @Override
    public List<Employee> readByID(Long ID) {
        try{
            for (Task1.database.models.Employee employee:Database.employees){
                if (employee.getID()==ID){
                    return (List<Employee>) employee;
                }
            }

        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public void update(int id, String newName, String newPosition) {

    }

    @Override
    public void delete(int id) {

    }
}
