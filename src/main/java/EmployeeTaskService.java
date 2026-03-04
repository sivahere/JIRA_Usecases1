import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeTaskService {

	//task inner class
    public static class Task {
        private String title;
        private String status;

        public Task(String title) {
            this.title = title;
            this.status = "TODO";
        }

        public String getTitle() {
            return title;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String newStatus) {
            this.status = newStatus;
        }

        @Override
        public String toString() {
            return title + " (" + status + ")";
        }
    }

    //emp inner class
    public static class Employee {
        private int id;
        private String name;
        private List<Task> tasks = new ArrayList<>();

        public Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public List<Task> getTasks() { return tasks; }
    }

    
    private Map<Integer, Employee> employeeMap = new HashMap<>();

    

    public void addEmployee(int id, String name) {
        if (employeeMap.containsKey(id)) {
            System.out.println("Employee already exists!");
            return;
        }
        employeeMap.put(id, new Employee(id, name));
        System.out.println("Employee added: " + name);
    }

    

    public void assignTask(int empId, String taskName) {
        Employee emp = employeeMap.get(empId);

        if (emp == null) {
            System.out.println("Employee not found!");
            return;
        }

        
        for (Task t : emp.getTasks()) {
            if (t.getTitle().equalsIgnoreCase(taskName)) {
                System.out.println("Task already exists for this employee!");
                return;
            }
        }

        emp.getTasks().add(new Task(taskName));
        System.out.println("Task assigned to " + emp.getName());
    }

    public void updateTaskStatus(int empId, String taskName, String newStatus) {
        Employee emp = employeeMap.get(empId);

        if (emp == null) {
            System.out.println("Employee not found!");
            return;
        }

        for (Task t : emp.getTasks()) {
            if (t.getTitle().equalsIgnoreCase(taskName)) {
                t.setStatus(newStatus);
                System.out.println("Status updated");
                return;
            }
        }

        System.out.println("Task not found!");
    }

    public void displayEmployee(int empId) {
        Employee emp = employeeMap.get(empId);

        if (emp == null) {
            System.out.println("Employee not found!");
            return;
        }

        System.out.println("\nEmployee: " + emp.getName());
        System.out.println("Tasks:");

        if (emp.getTasks().isEmpty()) {
            System.out.println("No tasks assigned.");
            return;
        }

        for (Task t : emp.getTasks()) {
            System.out.println("- " + t);
        }
    }

    public void displayAll() {
        System.out.println("\n All Employees & Tasks ");

        for (Employee e : employeeMap.values()) {
            System.out.println("\nID: " + e.getId() + " | Name: " + e.getName());

            if (e.getTasks().isEmpty()) {
                System.out.println("  No tasks.");
            } else {
                for (Task t : e.getTasks()) {
                    System.out.println("  - " + t);
                }
            }
        }
    }
}