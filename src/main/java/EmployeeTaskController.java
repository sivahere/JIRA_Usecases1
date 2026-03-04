public class EmployeeTaskController {

    public static void main(String[] args) {

        EmployeeTaskService service = new EmployeeTaskService();

        
        service.addEmployee(1, "Siva");
        service.addEmployee(2, "Kumar");

        
        service.assignTask(1, "Prepare report");
        service.assignTask(1, "Attend meeting");
        service.assignTask(2, "Testing module");

        
        service.assignTask(1, "Prepare report");

        
        service.updateTaskStatus(1, "Prepare report", "IN-PROGRESS");

        
        service.displayEmployee(1);
        service.displayEmployee(2);

        
        service.displayAll();
    }
}