/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import objects.SalaryHistory;
import objects.Worker;

/**
 *
 * @author Admin
 */
public class LCKValidation {

    private ArrayList<Worker> lw;
    private ArrayList<SalaryHistory> sh;

    public LCKValidation() {
    this.lw = new ArrayList<>();
    this.sh = new ArrayList<>();
}

    public LCKValidation(ArrayList<Worker> lw, ArrayList<SalaryHistory> sh) {
        this.lw = new ArrayList<>();
        this.sh = new ArrayList<>();
    }

    public int displayMenu() {
        System.out.println("======== Worker Management ========");
        System.out.println("1. Add worker.");
        System.out.println("2. Increase salary for worker.");
        System.out.println("3. Decrease salary for worker");
        System.out.println("4. Show adjusted salary worker information");
        System.out.println("5. Show payRoll");
        System.out.println("6 . Exit");
        System.out.print("Enter your choice: ");
        int choice = Validation.checkNumberLimit(1, 6);
        return choice;
    }

    public void run() {
        while (true) {
            int choice = displayMenu();
            switch (choice) {
                case 1:
                    addWorker(lw);
                    break;
                case 2:
                    changeSalary(lw, sh, 1);
                    break;
                case 3:
                    changeSalary(lw, sh, 2);
                    break;
                case 4:
                    printListHistory(sh);
                    break;
                case 5:
                     printPayRoll(lw);
                     break;
                case 6:
                     System.out.println("Goodbye!");
                    return;
            }
        }
    }

    private void addWorker(ArrayList<Worker> lw) {
        // Loại bỏ while (true) ở đây để không bị kẹt trong việc thêm mới liên tục
        System.out.println("Enter code: ");
        String id = Validation.checkInputID();
        
        if(Validation.checkIdExists(lw, id)){
            System.err.println("Code(id) already exists.");
            return;
        }
        System.out.println("Enter name: ");
        String name = Validation.checkInputName();
        System.out.println("Enter age: ");
        int age = Validation.checkNumberLimit(18,50);
        System.out.println("Enter Work Location: ");
        String workLocation = Validation.checkInputString("^[A-Za-z][A-Za-z ]*[A-Za-z]$","Error Work Location!");
        System.out.println("Enter salary: ");
        int salary = Validation.checkSalary();
        
        if(Validation.checkWorkerDuplicate(lw, id, name, age, workLocation, salary)){
                    System.err.println("Duplicate worker information.");
        }else{
            lw.add(new Worker(id, name, age, workLocation, salary));
            System.out.println("Successfull");
        }
    }

    public void changeSalary(ArrayList<Worker> lw, ArrayList<SalaryHistory> sh, int status) {
    if (lw.isEmpty()) {
        System.err.println("List empty.");
        return;
    }
    
    System.out.print("Enter code: ");
    String id = Validation.checkInputID();
    Worker worker = getWorkByCode(lw, id);
    
    // 1. Thoát sớm (Early Return) nếu không tìm thấy nhân viên
    if (worker == null) {
        System.err.println("Not exist worker.");
        return; 
    }
    
    int salaryCurrent = worker.getSalary();
    int amount; // Số tiền muốn tăng/giảm
    int salaryUpdate;
    String statusStr = (status == 1) ? "UP" : "DOWN"; // Xác định trạng thái ngay từ đầu

    // 2. Vòng lặp yêu cầu nhập phần trăm muốn cộng/trừ
    while (true) {
        System.out.print("Enter percentage to " + (status == 1 ? "increase" : "decrease") + " (%): ");
        // Tận dụng lại hàm checkSalary() để đảm bảo người dùng nhập số dương > 0
        int percentage = Validation.checkSalary(); 
        // Tính ra số tiền thực tế dựa trên phần trăm
        int amountChange = (salaryCurrent * percentage) / 100;
        if (status == 1) { // Tăng lương
            salaryUpdate = salaryCurrent + amountChange;
            break;
        } else { // Giảm lương
            // Ràng buộc logic: Không thể giảm 100% hoặc hơn 100% lương được
            if (percentage >= 100) {
                System.err.println("Percentage to decrease must be less than 100%.");
            } else {
                salaryUpdate = salaryCurrent - amountChange;
                break;
            }
        }
    }
    // 3. Ghi lịch sử và cập nhật lương (Chỉ viết 1 lần duy nhất ở cuối hàm)
    sh.add(new SalaryHistory(statusStr, getCurrentDate(), worker.getId(),
            worker.getName(), worker.getAge(), salaryUpdate,
            worker.getWorkLocation()));
    worker.setSalary(salaryUpdate);
    // 4. Sửa lại thành thông báo màu mặc định
    System.out.println("Update success!");
}
    
    private void printListHistory(ArrayList<SalaryHistory> sh) {
    if (sh.isEmpty()) {
        System.out.println("Nothing!");
        return;
    }
    Collections.sort(sh); // Vẫn nên sắp xếp để dễ theo dõi
    for (SalaryHistory s : sh) {
        // Java sẽ tự động gọi hàm toString() mà bạn vừa viết ở trên
        System.out.println(s); 
    }
}

    private Worker getWorkByCode(ArrayList<Worker> lw, String id) {
        for(Worker worker : lw){
            if(id.equalsIgnoreCase(worker.getId())){
            return worker;
            }
        }
        return null;
    }

    private String getCurrentDate() {
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        Calendar calendar = Calendar.getInstance();
        return dateFormat.format(calendar.getTime());
    }

    private void printPayRoll(ArrayList<Worker> lw) {
        System.out.println("=========Worker Payment=======");
        if(lw.isEmpty()){
            System.out.println("Nothing!");
            return;
        }
        Collections.sort(lw);
        for(Worker w : lw){
            System.out.println(w);
        }
     }

    

}
