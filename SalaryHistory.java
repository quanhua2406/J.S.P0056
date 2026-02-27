/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objects;

/**
 *
 * @author Admin
 */
public class SalaryHistory extends Worker {
    
    private String status;
    private String date;

    public SalaryHistory() {
    }

    public SalaryHistory(String status, String date, String id, String name, int age, String workLocation, int salary) {
        this(status, date, id, name, age, salary, workLocation);
    }

    public SalaryHistory(String status, String date, String id, String name, int age, int salary, String workLocation) {
        super(id, name, age, workLocation, salary);
        this.status = status;
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
    
    @Override
public String toString() {
    // Vì các thuộc tính id, name... là private trong Worker, ta dùng getter
    return "Mã: " + getId() + 
           "- Tên: " + getName() + 
           "- Tuổi: " + getAge() + 
           "- Lương: " + getSalary() + 
           "- Trạng thái: " + status + 
           "- Ngày: " + date;
}
    
}
