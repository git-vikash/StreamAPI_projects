package org.example;

import java.util.List;

public class EmployeeDataBase {
    public static List<Employee> getAllEmployees(){
        Project project1 = new Project("P001", "Project Alpha", "Client A", "Alice");
        Project project2 = new Project("P002", "Project Beta", "Client B", "Bob");
        Project project3 = new Project("P003", "Project Gamma", "Client C", "Charlie");
        Project project4 = new Project("P004", "Project Delta", "Client D", "David");
        Project project5 = new Project("P005", "Project Epsilon", "Client E", "Eve");
        Project project6 = new Project("P006", "Project Zeta", "Client F", "Frank");
        Project project7 = new Project("P007", "Project Eta", "Client G", "Grace");
        Project project8 = new Project("P008", "Project Theta", "Client H", "Hannah");
        Project project9 = new Project("P009", "Project Iota", "Client I", "Ian");
        Project project10 = new Project("P010", "Project Kappa", "Client J", "Judy");

        Employee employee1 = new Employee("emp1",1,"IT",75000,"M",List.of(project1,project2));
        Employee employee2 = new Employee("emp2",2,"HR",65000,"F",List.of(project3));
        Employee employee3 = new Employee("emp3",3,"Finance",80000,"M",List.of(project6));
        Employee employee4 = new Employee("emp4",4,"Marketing",70000,"F",List.of(project7,project8));
        Employee employee5 = new Employee("emp5",5,"Sales",72000,"M",List.of(project10));
        Employee employee6 = new Employee("emp6",6,"IT",78000,"F",List.of(project4,project5,project9));
        Employee employee7 = new Employee("emp7",7,"Sales",72000,"M",List.of(project10));
        Employee employee8 = new Employee("emp8",8,"IT",78000,"F",List.of(project4,project5,project9));
        return List.of(employee1,employee2,employee3,employee4,employee5,employee6,employee7,employee8);


    }
}
