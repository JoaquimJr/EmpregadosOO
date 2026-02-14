package entities;

import java.util.ArrayList;
import java.util.List;

public class Department {
  private String name;
  private int payDay;
  private Address address;

  public Department() {
  }

  public Department(String name, int payDay, Address address) {
    this.name = name;
    this.payDay = payDay;
    this.address = address;
  }

  public List<Employee> listEmployee = new ArrayList<>();

  public void setName(String name) {
    this.name = name;
  }

  public String getName() {
    return this.name;
  }

  public void setPayDay(Integer payDay) {
    this.payDay = payDay;
  }

  public Integer getPayDay() {
      return this.payDay;
  }

  public void setAddress(Address address) {
    this.address = address;
  }

  public Address getAddress() {
    return this.address;
  }

  public void addEmployee(Employee employee) {
    listEmployee.add(employee);
  }

  public void removeEmployee(String employeeName) {

    for(int i = 0; i < listEmployee.size(); i++) {
      if(employeeName.equals(listEmployee.get(i).getName())) {
        listEmployee.remove(i);
      }
    }
  }

  public double payroll() {
    double somaSalario = 0.0;
    for(Employee worker: listEmployee) {
      somaSalario += worker.getSalary();
    }
    return somaSalario;
  }

}