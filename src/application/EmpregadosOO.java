package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Department;
import entities.Address;
import entities.Employee;

public class EmpregadosOO {

  public static void main(String[] args) {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    System.out.print("Nome do departamento: ");
    String departamento = sc.nextLine();

    System.out.print("Dia do pagamento: ");
    int payDay = sc.nextInt();
    sc.nextLine();

    //Department dept = new Department(departamento, payDay);

    System.out.print("Email: ");
    String email = sc.nextLine();

    System.out.print("Telefone: ");
    String phone = sc.nextLine();

    Address address = new Address(email, phone);
    Department dept = new Department(departamento, payDay, address);

    System.out.print("Quantos funcionários tem o departamento: ");
    int numFuncionarios = sc.nextInt();
    //sc.nextLine();

    for(int i = 0; i < numFuncionarios; i++) {

      System.out.println("Dados do funcionario "+ (i+1));
      sc.nextLine();

      System.out.print("Nome: ");
      String nome = sc.nextLine();

      System.out.print("Salário: ");
      double salario = sc.nextDouble();

      Employee employee = new Employee(nome, salario);
      dept.addEmployee(employee);
    }

    showReport(dept);

    /*System.out.println();
    System.out.print("Remover funcionário: ");
    sc.nextLine();
    String funcionario = sc.nextLine();

    dept.removeEmployee(funcionario);

    showReport(dept); */

    sc.close();
  }

  private static void showReport(Department dept) {

    System.out.println();
    System.out.println("FOLHA DE PAGAMENTO:");

    System.out.print("Departamento " + dept.getName() + " = R$ " + dept.payroll());

    System.out.println();
    System.out.println("Funcionários:");

    for (Employee funcionarios: dept.listEmployee) {
      System.out.println(funcionarios.getName());
    }
    System.out.print("Para dúvidas favor entrar em contato: "+ dept.getAddress().getEmail());
  }

}
