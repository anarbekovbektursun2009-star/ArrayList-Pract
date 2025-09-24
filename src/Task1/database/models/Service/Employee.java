package Task1.database.models.Service;

import java.util.Collection;
import java.util.List;

public interface Employee {
    // CREATE
    void create(Employee employee);

    // READ (бардыгын чыгаруу)
    Collection<Task1.database.models.Employee> readAll();
    List<Employee> readByID(Long ID);

    // UPDATE
    void update(int id, String newName, String newPosition);

    // DELETE
    void delete(int id);
}
