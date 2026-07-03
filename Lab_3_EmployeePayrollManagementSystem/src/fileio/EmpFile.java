/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fileio;

import models.Employee;
import models.Role;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Minh
 */
public class EmpFile {

    private final String path = "employees.txt";   
    public List<Employee> load() throws Exception {
        List<Employee> empList = new ArrayList<>();
        File f = new File(path);

        if (!f.exists()) {
            return empList;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line; // 
            
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                
                try {
                    String[] arr = line.split(",");
                    // Đề bài yêu cầu 7 trường dữ liệu
                    if (arr.length != 7) {
                        throw new Exception("Invalid data length");
                    }
                    // Tách và xóa khoảng trắng (Trim)
                    String id = arr[0].trim();
                    String name = arr[1].trim();
                    Role role = Role.fromString(arr[2].trim());
                    double baseSalary = Double.parseDouble(arr[3].trim());
                    int workingDays = Integer.parseInt(arr[4].trim());
                    double bonus = Double.parseDouble(arr[5].trim());
                    String status = arr[6].trim();
                    // Ktra định dạng (Constraints từ đề bài) 
                    if (!id.matches("^E\\d{3}$")) {
                        throw new Exception("Invalid ID format");
                    }                
                    if (name.isEmpty()) {
                        throw new Exception("Name cannot be empty");
                    }                
                    if (role == null) {
                        throw new Exception("Invalid Role");
                    }              
                    if (baseSalary <= 0) {
                        throw new Exception("Base salary must be > 0");
                    }
                    if (workingDays < 0 || workingDays > 26) {
                        throw new Exception("Working days must be between 0 and 26");
                    }
                    if (bonus < 0) {
                        throw new Exception("Bonus cannot be negative");
                    }
                    // Status: active or inactive
                    if (!status.equalsIgnoreCase("active") && !status.equalsIgnoreCase("inactive")) {
                        throw new Exception("Invalid status");
                    }
                    // KIỂM TRA TRÙNG LẶP ID (Trong cùng file đang đọc)
                    boolean isDuplicate = false;
                    for (Employee e : empList) {
                        if (e.getId().equalsIgnoreCase(id)) {
                            isDuplicate = true;
                            break;
                        }
                    }
                    if (isDuplicate) {
                        throw new Exception("Duplicate ID in file");
                    }
                    // Nếu vượt qua tất cả, mới thêm vào danh sách tạm
                    empList.add(new Employee(id, name, role, baseSalary, workingDays, bonus, status));
                } catch (Exception ex) {
                    // NẾU CÓ LỖI: In thông báo và dùng continue để đọc tiếp các dòng sau
                    System.out.println("Skipped invalid line: " + line + " (" + ex.getMessage() + ")");
                    continue; 
                }
            }
        } catch (IOException e) {
            // Chỉ bắt lỗi IO (ví dụ file bị khóa, không đọc được)
            throw new Exception("Load data failed!");
        }
        return empList;
    }

    public void save(List<Employee> list) throws Exception {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            for (Employee e : list) {
                pw.println(e.toString());
            }
        } catch (IOException e) {
            throw new Exception("Save data failed!");
        }
    }
}