package Task1.database.models;

import java.util.List;

public class Pharmacy {
    private Long id;
    private String name;
    private String addres;
    private List <Employee> employeeList;
    private List <Medicine> medicinesList;


    public Pharmacy() {
    }

    public Pharmacy(Long id, String name, String addres, List<Employee> employeeList, List<Medicine> medicinesList) {
        this.id = id;
        this.name = name;
        this.addres = addres;
        this.employeeList = employeeList;
        this.medicinesList = medicinesList;
    }
    public Pharmacy(Long id, String name, String addres) {
        this.id = id;
        this.name = name;
        this.addres = addres;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddres() {
        return addres;
    }

    public void setAddres(String addres) {
        this.addres = addres;
    }

    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    public List<Medicine> getMedicinesList() {
        return medicinesList;
    }

    public void setMedicinesList(List<Medicine> medicinesList) {
        this.medicinesList = medicinesList;
    }

    @Override
    public String toString() {
        return "Task1.database.models.Pharmacy{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", addres='" + addres + '\'' +
                ", employeeList=" + employeeList +
                ", medicinesList=" + medicinesList +
                '}';
    }
}
